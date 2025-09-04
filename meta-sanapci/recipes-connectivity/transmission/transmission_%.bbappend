FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += " \
    file://settings.json \
    "

do_install:append() {
    install -d -m 755 ${D}/root/.config
    install -d -m 755 ${D}/root/.config/transmission-daemon/
    install -m 660 ${WORKDIR}/settings.json ${D}/root/.config/transmission-daemon/
}

FILES:${PN} += "/root/.config/transmission-daemon/settings.json"