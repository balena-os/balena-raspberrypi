require recipes-kernel/linux/linux-raspberrypi_6.12.inc
require recipes-kernel/linux/linux-raspberrypi-extension.inc

# No bbappend matches this recipe name. Require the shared configuration
# directly.
require linux-raspberrypi-balena_6.12.inc

# One extension kernel carries both capabilities. balena-rt-extension and
# balena-ebpf-extension install this same kernel, so both fragments land
# in each image.
inherit kernel-rt kernel-ebpf

# Raspberry Pi in-tree defconfigs pin CONFIG_LSM, so the BPF LSM cannot attach
# without this. kernel-ebpf asserts the result.
KERNEL_LSM_APPEND = "bpf"
