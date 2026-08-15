Feature: Validating place API's
@AddPlace @Regression
Scenario: Verify place is successfully added using AddPlaceAPI

Given Add place payload "<name>" "<address>" "<language>"
When user calls "AddPlaceAPI" with "post" http request
Then the API call got success with status code 200
And "status" in response body is "OK"
And "scope" in response body is "APP"
And verify place_id created maps to "<name>" using "GetPlaceAPI"

Examples: 

|name| address| language|
|sanju| kurla| hindi|
#|prachi|airoli|marathi|

@DeletePlace @Regression
Scenario: Verify if Delete place functionality working

Given DeletePlace payload
When user calls "DeletePlaceAPI" with "delete" http request
Then the API call got success with status code 200
#And "status" in response body is "OK"