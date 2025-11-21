import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// ---------------------------------------------------------
// TEST CASE: ADD EMPLOYEE (Versi Bersih & Aman)
// ---------------------------------------------------------
// 1. Buka Browser & Login
WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/')

WebUI.maximizeWindow()

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username'), 10)

WebUI.setText(findTestObject('Page_OrangeHRM/input_Username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Page_OrangeHRM/btn_Login'))

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/text_Header'), 10)

// 2. Masuk Menu PIM & Klik Add
WebUI.click(findTestObject('Page_OrangeHRM/menu_PIM'))

WebUI.click(findTestObject('Page_OrangeHRM/btn_Add'))

// --- GENERATE NAMA (Disederhanakan) ---
String uniqueId = System.currentTimeMillis().toString().substring(8)

String firstName = 'KatalonUser'

String middleName = 'Rizky'

String lastName = 'Test_' + uniqueId

// --- SIMPAN KE GLOBAL VARIABLE (Format String yang lebih rapi) ---
// Menggunakan GString "${...}" agar tidak perlu banyak tanda plus (+)
GlobalVariable.G_NamaKaryawan = "$firstName $middleName $lastName"

println('NAMA FIX YANG AKAN DISIMPAN: ' + GlobalVariable.G_NamaKaryawan)

// --- INPUT KE FORM (DENGAN PENGAMANAN CLEAR TEXT) ---
// Tunggu kolom muncul
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_FirstName'), 10)

// 1. Isi First Name
WebUI.clearText(findTestObject('Page_OrangeHRM/input_FirstName') // Hapus isi lama/otomatis
    )

WebUI.setText(findTestObject('Page_OrangeHRM/input_FirstName'), firstName)

// 2. Isi Middle Name
WebUI.clearText(findTestObject('Page_OrangeHRM/input_MiddleName'))

WebUI.setText(findTestObject('Page_OrangeHRM/input_MiddleName'), middleName)

// 3. Isi Last Name
WebUI.clearText(findTestObject('Page_OrangeHRM/input_LastName'))

WebUI.setText(findTestObject('Page_OrangeHRM/input_LastName'), lastName)

// 4. (PENTING) Pastikan Employee ID tidak mengganggu
// OrangeHRM suka otomatis isi ID. Kita biarkan saja atau clear jika mau custom.
// WebUI.clearText(findTestObject('Page_OrangeHRM/Employee id'))
// Klik Simpan
WebUI.click(findTestObject('Page_OrangeHRM/btn_Save'))

// --- VERIFIKASI ---
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessSave'), 10)

WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessSave'), 5)

WebUI.delay(2)

WebUI.closeBrowser()

