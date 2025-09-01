Feature:Validating Place API's
@AddPlace
Scenario Outline:Verify is place successfully added using AppPlace api

Given Add Place payload with "<name>" "<address>" "<language>"
When User calls "AddPlaceAPI" with "POST" http request
Then the API call got success code 200
And "status" is response body is "OK"
And "scope" is response body is "APP"
Then verify placeID created get maps to "GetPlaceAPI" and data is equal to "<name>" 

Examples:
|name|address|language|
|Frontline house|29, side layout, cohen 09|English|
#|BB house|230, side layout, cohen 09|Spanish|
#|CC house|280, side layout, cohen 09|French|

@DeletePlace
Scenario: Verify is place successfully deleted using DeleteAPI
Given DeletePlace payload
When User calls "deletePlaceAPI" with "POST" http request
Then the API call got success code 200
And "status" is response body is "OK"