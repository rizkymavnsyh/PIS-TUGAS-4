import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.Keys as Keys

// ---------------------------------------------------------
// TEST CASE: RECRUITMENT - FULL CRUD (Create, Read, Delete)
// ---------------------------------------------------------
// --- PRE-CONDITION: Login ---
WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/')

WebUI.maximizeWindow()

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username'), 10)

WebUI.setText(findTestObject('Page_OrangeHRM/input_Username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Page_OrangeHRM/btn_Login'))

// Masuk Menu Recruitment
WebUI.click(findTestObject('Page_OrangeHRM/menu_Recruitment'))

// ==================================================
// 1. CREATE CANDIDATE
// ==================================================
WebUI.waitForElementClickable(findTestObject('Page_OrangeHRM/btn_Add_Recruitment'), 10)

WebUI.click(findTestObject('Page_OrangeHRM/btn_Add_Recruitment'))

// Generate Data Unik
String uniqueId = System.currentTimeMillis().toString().substring(9)

String firstName = 'Candidate'

String middleName = 'Middle' // Declared and initialized middleName

String lastName = 'Test_' + uniqueId

// fullName is still constructed for logging/reference, but not used for search
String fullName = (((firstName + ' ') + middleName) + ' ') + lastName

String email = ('candidate' + uniqueId) + '@katalon.com'

println('Membuat Kandidat: ' + fullName)

// Isi Form
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_FirstName_Recruitment'), 10)

WebUI.setText(findTestObject('Page_OrangeHRM/input_FirstName_Recruitment'), firstName)

WebUI.setText(findTestObject('Page_OrangeHRM/input_MiddleName_Recruitment'), middleName)

WebUI.setText(findTestObject('Page_OrangeHRM/input_LastName_Recruitment'), lastName)

WebUI.setText(findTestObject('Page_OrangeHRM/input_Email_Recruitment'), email)

// Simpan
WebUI.click(findTestObject('Page_OrangeHRM/btn_Save_Recruitment'))

// Verifikasi Sukses Create
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessSave_Recruitment'), 10)

WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessSave_Recruitment'), 5)

// ==================================================
// 2. READ (SEARCH CANDIDATE)
// ==================================================
// Kembali ke halaman list
WebUI.click(findTestObject('Page_OrangeHRM/menu_Recruitment'))

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), 10)

// Ketik Nama (Autocomplete Handling) - MENGGUNAKAN LAST NAME SAJA
WebUI.setText(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), lastName)

WebUI.delay(3 // Tunggu saran muncul
    )

WebUI.sendKeys(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), Keys.chord(Keys.ARROW_DOWN, Keys.ENTER))

// Klik Search
WebUI.click(findTestObject('Page_OrangeHRM/btn_Search_Recruitment'))

// Verifikasi Hasil (Checkbox harus muncul)
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Recruitment'), 10)

// ==================================================
// 3. DELETE CANDIDATE
// ==================================================
// Kembali ke menu utama untuk reset halaman
WebUI.click(findTestObject('Page_OrangeHRM/menu_Recruitment'))

// Cari lagi (MENGGUNAKAN LAST NAME SAJA)
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), 10)

WebUI.setText(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), lastName)

WebUI.delay(3)

WebUI.sendKeys(findTestObject('Page_OrangeHRM/candidate_Name_Recruitment'), Keys.chord(Keys.ARROW_DOWN, Keys.ENTER))

WebUI.click(findTestObject('Page_OrangeHRM/btn_Search_Recruitment'))

// Klik Checkbox & Hapus
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Recruitment'), 10)

WebUI.click(findTestObject('Page_OrangeHRM/checkbox_FirstRow_Recruitment'))

WebUI.click(findTestObject('Page_OrangeHRM/btn_Delete_Selected_Recruitment'))

// Tunggu pop-up muncul stabil
WebUI.delay(2)

// Pastikan tombol benar-benar bisa diklik
WebUI.waitForElementClickable(findTestObject("Page_OrangeHRM/btn_Confirm_Yes_Recruitment"), 10)

// Klik
WebUI.click(findTestObject("Page_OrangeHRM/btn_Confirm_Yes_Recruitment"))

// Verifikasi Hapus Sukses
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/msg_SuccessDelete_Recruitment'), 10)

WebUI.verifyElementPresent(findTestObject('Page_OrangeHRM/msg_SuccessDelete_Recruitment'), 5)

WebUI.closeBrowser()

