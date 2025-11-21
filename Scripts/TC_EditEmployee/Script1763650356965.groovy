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
// TEST CASE: EDIT EMPLOYEE (Menggunakan Global Variable)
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
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/menu_PIM'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/menu_PIM'))

// --- LANGKAH 1: Cari Karyawan ---
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/employee_Name'), 10)

// [UPDATED] Menggunakan Variable Global (Bukan diketik manual lagi)
println "Mencari karyawan untuk diedit: " + GlobalVariable.G_NamaKaryawan
WebUI.setText(findTestObject('Page_OrangeHRM/employee_Name'), GlobalVariable.G_NamaKaryawan)

WebUI.click(findTestObject('Page_OrangeHRM/btn_Search'))

// --- LANGKAH 2: Klik tombol Edit (Pensil) ---
// Tunggu hasil search muncul (Icon pensil)
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/icon_Pencil'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/icon_Pencil'))

// --- LANGKAH 3: Pindah ke Tab "Job" ---
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/tab_Job'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/tab_Job'))

// --- LANGKAH 4: Ubah Job Title (Handling Custom Dropdown) ---
// OrangeHRM tidak pakai <select>, jadi kita klik manual
WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/dropdown_JobTitle'), 10)
WebUI.click(findTestObject('Page_OrangeHRM/dropdown_JobTitle')) // Klik panah dropdown

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/option_AccountAssistant'), 5)
WebUI.click(findTestObject('Page_OrangeHRM/option_AccountAssistant')) // Pilih jabatan baru

// Simpan Perubahan
WebUI.click(findTestObject('Page_OrangeHRM/btn_Save'))

// Verifikasi Sukses
WebUI.verifyTextPresent('Successfully Updated', false, FailureHandling.OPTIONAL)

// (Opsional) Tutup Browser
WebUI.closeBrowser()