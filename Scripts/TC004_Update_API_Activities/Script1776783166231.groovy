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
import groovy.json.JsonSlurper
import com.kms.katalon.core.util.KeywordUtil

// Test Data
def id = 6
def payload = [
	id: id,
	title: "Update Activity",
	dueDate: "2026-04-21T12:00:00.000Z",
	completed: false
]

// Send request
def response = WS.sendRequest(findTestObject('API Activities/Put API Activities by Id', [('id') : '6', ('title') : 'Update Activity', ('completed') : 'false']))

//Verify status code
WS.verifyResponseStatusCode(response, 200)

// Parse response
def jsonResponse = new JsonSlurper().parseText(response.getResponseText())

// Validasi structure
assert jsonResponse.id instanceof Integer
assert jsonResponse.title instanceof String
assert jsonResponse.completed instanceof Boolean
assert jsonResponse.dueDate != null

// Validasi data sesuai payload
assert jsonResponse.id == id
assert jsonResponse.title == payload.title
assert jsonResponse.completed == payload.completed

// Logging
KeywordUtil.logInfo("Updated ID: " + jsonResponse.id)
KeywordUtil.logInfo("Updated Title: " + jsonResponse.title)

