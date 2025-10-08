# TFNU Lab #3 Servlets

Bringing the servlet application on the Web Browser.
![image](https://user-images.githubusercontent.com/97912482/217154618-c9bda32f-2bd6-49a7-9cd2-23b49a56a9c0.png)

Loading the Film.jsp page form with Datetime picker and Drop downs and text fields.
![image](https://user-images.githubusercontent.com/97912482/217154758-5094e0d6-9e70-4710-a92c-8f4e8575359e.png)

Filling up the data and sending it doPost method via POST call.
![image](https://user-images.githubusercontent.com/97912482/217155406-ae45d2bf-1ac9-4053-b9eb-9d7ee15a2cf4.png)

Data being displayed on the Payara Server Output.
![image](https://user-images.githubusercontent.com/97912482/217155545-a9107c0d-353c-44dd-aa77-877924bb277a.png)

Sending Wrong Data from the Form and Catching the violations on the Payara Server Output.
![image](https://user-images.githubusercontent.com/97912482/217155755-3f2ccbaa-a7f4-4fd6-920a-f5cd8b5aafbe.png)

Here the violations have been logged for the blank title field and future last updated date of the film.
![image](https://user-images.githubusercontent.com/97912482/217155793-f31541e2-8b73-45d5-b84a-121ab9d1d642.png)

Screenshot of throwing the validation on the film.jsp page and also displaying the error messages on the page in case of wrong input.
![image](https://user-images.githubusercontent.com/97912482/217156109-d0da49b3-fe06-40ab-8da0-c27f85e7cd93.png)

Screenshot of confirmation.jsp page in case of no error.

Before Submit 
![image](https://user-images.githubusercontent.com/97912482/217156426-b32dc0cc-ee60-4c4d-afeb-37fb8448fdaf.png)

After Submit 
![image](https://user-images.githubusercontent.com/97912482/217156463-4c22e7fa-732e-4988-a2f4-46be60d79e7b.png)

Screenshot displaying the connectivity to the database and creation of film after the row has been created.

DB screenshot before the submitting the form showing no rows for film_id 1003.
![image](https://user-images.githubusercontent.com/97912482/217156796-7bd6bc2c-3535-4af9-aab2-e9db526eb5eb.png)

Screenshot of the form for database submit.
![image](https://user-images.githubusercontent.com/97912482/217157048-4290674b-1e4c-43af-87e4-470b22ca9991.png)

DB screenshot after submitting the form showing 1003 film_id "The Avengers" has been added to the database.
We can see that data matches too.
![image](https://user-images.githubusercontent.com/97912482/217157213-6805f975-49a7-4259-a381-22ded59f930f.png)


## Forward vs Redirects
Redirect is slower than Redirect. In the forward the control is sent to another page. Redirects also sends the control to another page
but we can also send some parameters with it. With forward this option is not available and have implement sessions etc.

## Validation without bean validation
One way of doing validation is client side validation. i.e. Having javascript validate the bad inputs but bean type validation is very important
we can do the validation in plain old Java as well, writing the validation classes.

## This approach for scaling 100s of POJOs

This approach will become very repetive as there is a lots of boiler plate code that can be avoided by implementing frameworks as Java Server Faces,
Spring, Spring Boot and even Struts.

## Additional Dependencies ?

Because we are using injecting the JDBC connection into the application using the DataSource and annotation driven programming is being leveraged.
Which is very fast and very modern way of doing the JDBC connections.


