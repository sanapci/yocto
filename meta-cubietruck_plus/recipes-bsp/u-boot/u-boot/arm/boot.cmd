if test -z "${rootdev}" ; then
	echo "No root device configured"
	if itest.b *0x28 == 0x02 ; then
		echo "Detected boot from eMMC using /dev/mmcblk2p2 as root"
		setenv rootdev mmcblk2p2
	else
		echo "Detected boot from SD-Card using /dev/mmcblk0p2 as root"
		setenv rootdev mmcblk0p2
	fi
fi

setenv bootargs console=${console} console=tty1 root=/dev/${rootdev} rootwait panic=10 ${extra}
load mmc 0:1 ${fdt_addr_r} ${fdtfile} || load mmc 0:1 ${fdt_addr_r} boot/allwinner/${fdtfile}
load mmc 0:1 ${kernel_addr_r} zImage || load mmc 0:1 ${kernel_addr_r} boot/zImage || load mmc 0:1 ${kernel_addr_r} uImage || load mmc 0:1 ${kernel_addr_r} boot/uImage
bootz ${kernel_addr_r} - ${fdt_addr_r} || bootm ${kernel_addr_r} - ${fdt_addr_r}