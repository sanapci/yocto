SUMMARY = ""
DESCRIPTION = ""
SECTION = ""
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

SRC_URI = " \
    file://mnt.mount \
    "
DEPENDS = "sanapci"

inherit systemd

do_install() {
    unitfile_path="${D}${systemd_system_unitdir}"
    install -d ${unitfile_path}

    # /mnt/downloads
    install -m 0644 ${WORKDIR}/mnt.mount ${unitfile_path}/mnt-downloads.mount
	# ln -sf ../proc-fs-nfsd.mount ${D}${systemd_system_unitdir}/sysinit.target.wants/proc-fs-nfsd.mount
    sed -i '/What=/c\What=/dev/sda2' ${unitfile_path}/mnt-downloads.mount
    sed -i '/Where=/c\Where=/mnt/downloads' ${unitfile_path}/mnt-downloads.mount
    install -d ${D}/mnt/downloads
    chown -R sanapci:sanapci ${D}/mnt/downloads

    # /mnt/torrents
    install -m 0644 ${WORKDIR}/mnt.mount ${unitfile_path}/mnt-torrents.mount
    sed -i '/What=/c\What=/dev/sda1' ${unitfile_path}/mnt-torrents.mount
    sed -i '/Where=/c\Where=/mnt/torrents' ${unitfile_path}/mnt-torrents.mount
    install -d ${D}/mnt/torrents
    chown -R sanapci:sanapci ${D}/mnt/torrents
}

FILES:${PN} = " \
    ${systemd_system_unitdir}/mnt-downloads.mount \
    ${systemd_system_unitdir}/mnt-torrents.mount \
    /mnt/downloads \
    /mnt/torrents \
    "