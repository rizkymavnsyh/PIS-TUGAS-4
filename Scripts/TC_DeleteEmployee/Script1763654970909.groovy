import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

// ---------------------------------------------------------
// TEST CASE: DELETE EMPLOYEE (Menggunakan Global Variable)
// Website: https://opensource-demo.orangehrmlive.com/
// ---------------------------------------------------------

// --- PRE-CONDITION: Login & Masuk PIM ---
WebUI.openBrowser('')
WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/')
WebUI.maximizeWindow()

// Login
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username'), 10)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username'), 'Admin')
WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password'), 'hUKwJTbofgPU9eVlw/CnDQ==')
WebUI.click(findTestObject('Page_OrangeHRM/btn_Login'))

// Masuk Menu PIM
WebUI.click(findTestObject('Page_OrangeHRM/menu_PIM'))

// --- LANGKAH 1: Cari Karyawan yang Mau Dihapus ---
// Tunggu kolom pencarian muncul (Saya ubah timeout jadi 10 biar aman)
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/employee_Name'), 10)

// [UPDATED] Menggunakan Variable Global (Bukan hardcode lagi)
println "Mencari karyawan untuk dihapus: " + GlobalVariable.G_NamaKaryawan
WebUI.setText(findTestObject('Page_OrangeHRM/employee_Name'), GlobalVariable.G_NamaKaryawan)

WebUI.click(findTestObject('Page_OrangeHRM/btn_Search'))

// --- LANGKAH 2: Pilih Checkbox ---
// Tunggu tabel reload hasil pencarian
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/checkbox_FirstRow'), 10)

// Klik checkbox baris pertama (karena hasil search pasti cuma 1 orang yaitu dia)
WebUI.click(findTestObject('Page_OrangeHRM/checkbox_FirstRow'))

// --- LANGKAH 3: Klik Hapus & Konfirmasi ---
WebUI.click(findTestObject('Page_OrangeHRM/btn_Delete_Header'))

// Tunggu Pop-up Konfirmasi muncul
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/btn_Confirm_Yes'), 5)
WebUI.click(findTestObject('Page_OrangeHRM/btn_Confirm_Yes'))

// Verifikasi Sukses
WebUI.verifyTextPresent('Successfully Deleted', false, FailureHandling.OPTIONAL)

// Tutup Browser (Penting untuk membersihkan sesi)
WebUI.closeBrowser()