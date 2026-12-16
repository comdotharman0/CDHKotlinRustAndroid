use std::ffi::c_void;

#[no_mangle]
pub extern "system" fn Java_com_cdh_kotlinrust_NativeBridge_nativeCoreVersion(
    _env: *mut c_void,
    _receiver: *mut c_void,
) -> i32 {
    cdh_core::core_version() as i32
}
