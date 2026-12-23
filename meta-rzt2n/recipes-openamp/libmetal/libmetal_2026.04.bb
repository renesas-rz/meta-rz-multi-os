FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRCBRANCH ?= "master"
SRCREV ?= "c5389ea380a2824a069f06df357d7dddfc0942a9"
LIC_FILES_CHKSUM ?= "file://LICENSE.md;md5=f4d5df0f12dcea1b1a0124219c0dbab4"

SRC_URI:append = " \
    file://0001-machine-chipname-fix.patch \
  "

include libmetal.inc
