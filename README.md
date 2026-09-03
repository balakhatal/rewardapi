Rest API:-
Create Product:-

http://localhost:8080/createProduct   :-   This API is used to create/add product.
Request Body:-
{
    "pname": "Chappel",
    "pdesc": "Bata Chappel",
    "pdate": "2026-08-21",
    "pqty": 1,
    "pprice": 140
}


Add Customer:-

http://localhost:8080/addCustomer :-   This API is used create / add Customer.

Request Body:-
{
    "cname": "Prem",
    "crewardpoints": 0
}


Customer Purchase Product:-

http://localhost:8080/purchaseProduct/{CustomerName}/{ProductName}  :-  This API is used to Purchase product for Customer. We have to pass Customer name & Product name as Path Variable in API Request.

Request URI:-
http://localhost:8080/purchaseProduct/Deepak/Chappel


GET Reward Points:- 

http://localhost:8080/rewardpointsPerMonth/{StartDate}/{EndDate}  :-  This API is used to find Customers per month reward points and Customers total reward points in month Duration.  

Request URI:-
http://localhost:8080/rewardpointsPerMonth/2026-07-21/2026-08-26
