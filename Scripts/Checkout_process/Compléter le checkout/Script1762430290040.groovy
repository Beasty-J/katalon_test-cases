import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys


//Start scripting

//Open Browser
WebUI.openBrowser('https://www.saucedemo.com/')

WebUI.maximizeWindow()

//Set username
WebUI.setText(findTestObject('Object Repository/Login/input_Swag Labs_user-name'), 'standard_user')

//Set password
WebUI.setText(findTestObject('Object Repository/Login/input_Swag Labs_password'), 'secret_sauce')

//Click login
WebUI.click(findTestObject('Object Repository/Login/input_Swag Labs_login-button'))

//Click add to cart
WebUI.click(findTestObject('Object Repository/ParcoursProduits/button_29.99_add-to-cart-sauce-labs-backpack'))

WebUI.click(findTestObject('Object Repository/ParcoursProduits/button_49.99_add-to-cart-sauce-labs-fleece-jacket'))

WebUI.click(findTestObject('Object Repository/ParcoursProduits/button_9.99_add-to-cart-sauce-labs-bike-light'))

//Click the basket icon
WebUI.click(findTestObject('Object Repository/ParcoursProduits/a_Swag Labs_shopping_cart_link'))

//verify items
WebUI.verifyElementPresent(findTestObject('Object Repository/Your cart/span_Swag Labs_title'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Your cart/div_Description_inventory_item_name'), 3)

//Click checkout
WebUI.click(findTestObject('Object Repository/ParcoursProduits/button_Continue Shopping_checkout'))

//Checkout information
WebUI.setText(findTestObject('Object Repository/Checkout/input_Checkout Your Information_first-name'), 'Jenny')

WebUI.setText(findTestObject('Object Repository/Checkout/input_Checkout Your Information_last-name'), 'Ramamonjisoa')

WebUI.setText(findTestObject('Object Repository/Checkout/input_Checkout Your Information_postal-code'), '101')

WebUI.click(findTestObject('Object Repository/Checkout/input_Cancel_continue'))

//checkout overview
WebUI.verifyElementPresent(findTestObject('Object Repository/Before/span_Swag Labs_title'), 3)

not_run: WebUI.verifyElementPresent(findTestObject('Object Repository/Before/h3'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Before/div_Checkout Overview_cart_quantity_label'), 3)

not_run: WebUI.verifyElementPresent(findTestObject('Object Repository/Before/div_Description_cart_quantity'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Before/div_SauceCard 31337_summary_info_label'), 3)

not_run: WebUI.verifyElementPresent(findTestObject('Object Repository/Before/div_Your Cart_cart_quantity_label'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Before/button_Total 97.17_cancel'), 3)

//finish
WebUI.verifyElementClickable(findTestObject('Object Repository/Before/button_Cancel_finish'))

WebUI.click(findTestObject('Object Repository/Before/button_Cancel_finish'))

WebUI.closeBrowser()


