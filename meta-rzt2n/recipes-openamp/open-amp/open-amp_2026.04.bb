FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRCBRANCH ?= "master"
SRCREV ?= "23d4c5d7a5c5dd08b74d4ba828243988592337cb"
LIC_FILES_CHKSUM ?= "file://LICENSE.md;md5=dfc0adf4d04cc738ba65b7d3f587dca5"

SRC_URI:append = " \
        file://0001-change-addr-of-vring-desc-to-zero.patch \
  "

include open-amp.inc
