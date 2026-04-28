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
import groovy.json.JsonSlurper as JsonSlurper
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

// Send request
def response = WS.sendRequest(findTestObject('API Activities/Post API Activities', [('id') : '6', ('title') : 'Activity Test 1', ('dueDate') : '2026-04-21T08:17:55.985Z'
            , ('completed') : 'false']))

// Verify status code
WS.verifyResponseStatusCode(response, 200)

// Parse response
def jsonResponse = new JsonSlurper().parseText(response.getResponseText())

// Validasi structure
assert jsonResponse.id instanceof Integer

assert jsonResponse.title instanceof String

assert jsonResponse.completed instanceof Boolean

assert jsonResponse.dueDate != null

// Validasi data sesuai request
assert jsonResponse.id == 6

assert jsonResponse.title == 'Activity Test 1'

assert jsonResponse.completed == false

assert jsonResponse.dueDate == '2026-04-21T08:17:55.985Z'

// Logging
KeywordUtil.logInfo('Created ID: ' + jsonResponse.id)

KeywordUtil.logInfo('Title: ' + jsonResponse.title)

