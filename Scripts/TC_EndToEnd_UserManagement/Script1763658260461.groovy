import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// ---------------------------------------------------------
// TEST CASE: ADMIN - FULL CRUD (Create, Read, Update, Delete)
// ---------------------------------------------------------

// --- PRE-CONDITION: Login ---
WebUI.openBrowser('')
WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/')
WebUI.maximizeWindow()

// Login
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username'), 10)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username'), 'Admin')
WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password'), 'hUKwJTbofgPU9eVlw/CnDQ==')
WebUI.click(findTestObject('Page_OrangeHRM/btn_Login'))

// Masuk Menu Admin
WebUI.click(findTestObject('Page_OrangeHRM/menu_Admin'))

// ==================================================
// 1. CREATE USER
// ==================================================
// Pastikan Object 'btn_Add Admin' ada (bisa pakai btn_Add yang lama jika XPath sama)
WebUI.click(findTestObject('Page_OrangeHRM/btn_Add Admin'))

// --- Step A: Pilih User Role ---
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/dropdown_UserRole'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/dropdown_UserRole'))
WebUI.click(findTestObject('Page_OrangeHRM/option_Admin'))

// --- Step B: Isi Employee Name (Autocomplete) ---
String namaKaryawan = GlobalVariable.G_NamaKaryawan
if ((namaKaryawan == null) || (namaKaryawan == '')) {
	println('WARNING: Global Variable Kosong! Menggunakan nama default.')
	namaKaryawan = 'KatalonUser' // Ganti dengan nama yang pasti ada di PIM
}

println('Membuat User untuk Karyawan: ' + namaKaryawan)
WebUI.setText(findTestObject('Page_OrangeHRM/Employee Name Admin'), namaKaryawan)

// Tunggu saran muncul
WebUI.delay(3)
WebUI.sendKeys(findTestObject('Page_OrangeHRM/Employee Name Admin'), Keys.chord(Keys.ARROW_DOWN, Keys.ENTER))

// --- Step C: Pilih Status ---
WebUI.click(findTestObject('Page_OrangeHRM/dropdown_Status'))
WebUI.click(findTestObject('Page_OrangeHRM/option_Enabled'))

// --- Step D: Isi Username & Password ---
String uniqueUser = 'UserTest_' + System.currentTimeMillis().toString().substring(9)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username_Admin'), uniqueUser)
WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password_Admin'), 'hUKwJTbofgPU9eVlw/CnDQ==')
WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_ConfirmPass'), 'hUKwJTbofgPU9eVlw/CnDQ==')

// Simpan
WebUI.click(findTestObject('Page_OrangeHRM/btn_Save'))

// Validasi Sukses Create
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessSave'), 10)
WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessSave'), 5)

// ==================================================
// 2. READ USER (Search Awal)
// ==================================================
WebUI.click(findTestObject('Page_OrangeHRM/menu_Admin')) // Refresh halaman
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_SearchUsernameAdmin'), 10)
WebUI.setText(findTestObject('Page_OrangeHRM/input_SearchUsernameAdmin'), uniqueUser)
WebUI.click(findTestObject('Page_OrangeHRM/btn_Search'))

// Validasi hasil search muncul
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Admin'), 10)

// ==================================================
// 3. UPDATE USER (Edit Data)
// ==================================================
// Klik tombol Pensil
WebUI.click(findTestObject('Page_OrangeHRM/button_Edit_Admin'))

// Tunggu form edit loading
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username_Admin'), 10)

// Ubah Username (Tambahkan "_UPD")
String updatedUser = uniqueUser + '_UPD'
println('Mengubah Username menjadi: ' + updatedUser)

// --- [FIX: METODE HARD CLEAR (Ctrl+A -> Delete)] ---
// Langkah ini mencegah username menjadi ganda (Append)
WebUI.click(findTestObject('Page_OrangeHRM/input_Username_Admin')) // Fokus
WebUI.sendKeys(findTestObject('Page_OrangeHRM/input_Username_Admin'), Keys.chord(Keys.CONTROL, 'a')) // Select All
WebUI.sendKeys(findTestObject('Page_OrangeHRM/input_Username_Admin'), Keys.chord(Keys.BACK_SPACE)) // Hapus

// Baru ketik username baru (Dijamin bersih)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username_Admin'), updatedUser)

// Klik Save
WebUI.click(findTestObject('Page_OrangeHRM/btn_Save'))

// Validasi Sukses Update
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessUpdate'), 10)
WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessUpdate'), 5)

// ==================================================
// 4. DELETE USER (Hapus User yang SUDAH DIEDIT)
// ==================================================
// Reset halaman
WebUI.click(findTestObject('Page_OrangeHRM/menu_Admin'))

// Search menggunakan nama BARU (updatedUser)
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_SearchUsernameAdmin'), 10)
WebUI.setText(findTestObject('Page_OrangeHRM/input_SearchUsernameAdmin'), updatedUser)
WebUI.click(findTestObject('Page_OrangeHRM/btn_Search'))

// Klik Checkbox
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Admin'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Admin'))

// Klik Hapus
WebUI.click(findTestObject('Page_OrangeHRM/btn_Deleted_Admin'))

// Tunggu Pop-up & Klik Yes
WebUI.delay(2)
WebUI.click(findTestObject('Page_OrangeHRM/btn_Deleted_Yes_Admin'))

// Validasi Hapus Sukses
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessDelete'), 10)
WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessDelete'), 5)

WebUI.closeBrowser()