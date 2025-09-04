SUMMARY = ""
DESCRIPTION = ""
SECTION = ""
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

SRC_URI = "file://authorized_keys"

S = "${WORKDIR}/sources"
UNPACKDIR = "${S}"

EXCLUDE_FROM_WORLD = "1"

inherit useradd

USERADD_PACKAGES = "${PN}"

USERADD_PARAM:${PN} = "-p '' ${PN}"

do_install () {
	install -d -m 755 ${D}/home/${PN}

	# SSH key
	install -d -m 700 ${D}/home/${PN}/.ssh
	install -m 600 ${WORKDIR}/authorized_keys ${D}/home/${PN}/.ssh/authorized_keys

	# The new users and groups are created before the do_install
	# step, so you are now free to make use of them:
	chown -R ${PN} ${D}/home/${PN}
	chgrp -R ${PN} ${D}/home/${PN}
}

FILES:${PN} = "/home/${PN}"

# Prevents do_package failures with:
# debugsources.list: No such file or directory:
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
