#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""CardReader (com.skirky.cardreader) Block0 编解码与密钥推导参考实现。

用法：
  python mifare_block0.py --uid 11223344 --amount 12.34
  python mifare_block0.py --block "01 00 D2 04 00 29 ...(16 字节)"
  python mifare_block0.py --selftest

约定：余额单位为分，小端，位于 byte2(低)/byte3(高)。
"""
import argparse
import sys

INIT_DATA = bytes([0x01, 0x00, 0x00, 0x00, 0x00, 0xFF, 0x00, 0x00,
                   0x00, 0x00, 0x01, 0x00, 0x00, 0x01, 0x00, 0xFE])
INIT_DATA_2 = bytes([0x78, 0x8D, 0x04, 0x01, 0x88, 0x72, 0xAA, 0x00,
                     0xA0, 0x01, 0x01, 0x00, 0x00, 0x01, 0x01, 0x25])
VOID_DATA = bytes(16)


def _hex2b(s):
    s = s.replace(" ", "").replace(":", "").replace("-", "")
    if len(s) % 2:
        raise ValueError("hex 长度必须为偶数")
    return bytes(int(s[i:i + 2], 16) for i in range(0, len(s), 2))


def _b2hex(b):
    return b.hex().upper()


def uid_to_key(uid_hex):
    """MainActivity.PwdGenerator: '0A' + ~UID(每字节) + '81'，取前 6 字节。"""
    uid = _hex2b(uid_hex)
    inv = "".join("%02X" % ((~x) & 0xFF) for x in uid)
    key_hex = ("0A" + inv + "81")[:12]
    return key_hex


def decode_block0(block):
    if len(block) != 16:
        raise ValueError("Block0 必须 16 字节")
    cents = block[2] | (block[3] << 8)
    return {
        "cents": cents,
        "balance": round(cents / 100.0, 2),
        "bcc_ok": (block[0] == _xor(block[1:16])),
        "sum_ok": (block[1] == sum(block[2:5]) & 0xFF),
        "inv_ok": (block[5] == (~block[1]) & 0xFF),
        "tail_ok": (block[15] == (~sum(block[1:15])) & 0xFF),
        "reserved": _b2hex(block[6:15]),
    }


def build_block0(template, cents):
    """按 MainActivity.getDataWithBlockHexStr 的规则重算校验位。"""
    if len(template) != 16:
        raise ValueError("模板必须 16 字节")
    b = bytearray(template)
    v = cents & 0xFFFF
    b[2] = v & 0xFF
    b[3] = (v >> 8) & 0xFF
    b[4] = 0x00
    b[1] = (b[2] + b[3] + b[4]) & 0xFF
    b[5] = (~b[1]) & 0xFF
    b[15] = (~sum(b[1:15])) & 0xFF
    b[0] = 0
    b[0] = _xor(b[1:16])
    return bytes(b)


def _xor(data):
    x = 0
    for v in data:
        x ^= v
    return x & 0xFF


def _selftest():
    # 1. 密钥推导与 Java 实现一致
    assert uid_to_key("11223344") == "0AEEDDCCBB81", uid_to_key("11223344")
    assert uid_to_key("DEADBEEF") == "0A2152411081", uid_to_key("DEADBEEF")
    assert len(uid_to_key("04A21B5C668000")) == 12

    # 2. 编解码往返
    for cents in (0, 1, 100, 1234, 5000):
        blk = build_block0(INIT_DATA, cents)
        d = decode_block0(blk)
        assert d["cents"] == cents, (cents, d)
        assert d["bcc_ok"] and d["sum_ok"] and d["inv_ok"] and d["tail_ok"], d
        # 保留字节 6..14 沿用模板
        assert blk[6:15] == INIT_DATA[6:15], blk.hex()

    # 3. 手工验算示例：12.34 元 → 1234 → 0x04D2
    blk = build_block0(INIT_DATA, 1234)
    assert blk[2] == 0xD2 and blk[3] == 0x04
    assert blk[1] == (0xD2 + 0x04 + 0x00) & 0xFF
    assert blk[5] == (~blk[1]) & 0xFF
    print("[selftest] all assertions passed")
    print("[selftest] uid=11223344 key=%s" % uid_to_key("11223344"))
    print("[selftest] block(12.34)=%s" % _b2hex(blk))
    return 0


def main():
    ap = argparse.ArgumentParser(description="CardReader Block0 / 密钥参考实现")
    ap.add_argument("--uid", help="卡 UID 十六进制，如 11223344")
    ap.add_argument("--amount", help="余额（元），写入时使用")
    ap.add_argument("--block", help="待解析的 16 字节 Block0（hex）")
    ap.add_argument("--selftest", action="store_true")
    a = ap.parse_args()

    if a.selftest:
        return _selftest()
    if a.uid:
        print("key  =", uid_to_key(a.uid))
    if a.amount is not None:
        cents = int(round(float(a.amount) * 100))
        blk = build_block0(INIT_DATA, cents)
        print("cents =", cents)
        print("block =", _b2hex(blk))
        print("block2=", _b2hex(blk), "(与 Block0 相同，应用会写两次)")
        print("init2 =", _b2hex(INIT_DATA_2), "(Block1 预置头)")
    if a.block:
        print(decode_block0(_hex2b(a.block)))
    if not any([a.uid, a.block, a.amount is not None]):
        ap.print_help()
    return 0


if __name__ == "__main__":
    sys.exit(main())
