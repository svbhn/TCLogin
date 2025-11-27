import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Buka browser
WebUI.openBrowser('')

// Navigasi ke URL
WebUI.navigateToUrl('https://www.saucedemo.com/')

// Maksimalkan window
WebUI.maximizeWindow()

// Input username dari data file
WebUI.setText(findTestObject('Object Repository/Page_SwagLabs/input_Username'), username)

// Input password dari data file
WebUI.setText(findTestObject('Object Repository/Page_SwagLabs/input_Password'), password)

// Klik tombol Login
WebUI.click(findTestObject('Object Repository/Page_SwagLabs/button_Login'))

// Tunggu sebentar untuk loading
WebUI.delay(2)

// Verifikasi login berhasil atau gagal
if (username == 'locked_out_user') {
	// Untuk locked_out_user, verifikasi error message muncul
	WebUI.verifyElementPresent(findTestObject('Object Repository/Page_SwagLabs/div_ErrorMessage'), 5)
	WebUI.comment('User locked_out_user berhasil menampilkan error message')
	WebUI.takeScreenshot()
} else {
	// Untuk user yang valid, verifikasi URL berubah ke inventory
	String currentUrl = WebUI.getUrl()
	WebUI.verifyMatch(currentUrl, '.*inventory.*', true)
	WebUI.comment('Login berhasil untuk user: ' + username)
	WebUI.takeScreenshot()
}

// Tunggu 2 detik
WebUI.delay(2)

// Tutup browser
WebUI.closeBrowser()