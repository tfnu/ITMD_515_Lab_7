# Lab #4 ORM & JPA

## Business Domain

#### I have chosen the Inventory Business Domain, because it is one of the core domains of the corporate world. Regardless of the field of a company or size of an organization, One of the most valueable asset of the company is its inventory. In various industries such as Food Services, Retail and Manufacturing an inferior Inventory Management System can be detrimental to the growth of the company. However a well maintained Inventory System is instrumental in the rise of any organization.

#### The main goals of Inventory Management System are as follow:
  * To help the warehouse managers to keep track of the Inventory Levels of their products.
  * To help provide transparency in monitoring the chain of flow of products/goods from their suppliers.
  * It can provide data analytics to stake holders to do the predective analysis. For instance. by predicting the sales numbers a company can plan accordingly.
  * It helps in the ensuring the maximum resource efficiency.

#### Inventory Schema Initial Design

![image](https://user-images.githubusercontent.com/97912482/218637770-cc74a9cf-d3a4-46fd-a3ab-0ca5dd3f9d87.png)

#### I have exercised the Lab #4 using Product table in the above illustrated Schema. The tables related to the Inventory Management Schema are
  * Product
  * OrderDetails
  * Category
  * Order
  * Customer

#### I will add more entities to the schema with time.

## Test Results
### JPA Test Class Results
#### Create Test Result
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Feb 13, 2023 10:23:28 PM org.hibernate.validator.internal.util.Version <clinit>
INFO: HV000001: Hibernate Validator 7.0.5.Final
[EL Info]: 2023-02-13 22:23:28.832--ServerSession(842422776)--EclipseLink, version: Eclipse Persistence Services - 3.0.3.v202208191135

createTest : Before Reading the Data Product{id=5, name=CREATE_ME, description=Brazilian Coffee, createdAt=2023-02-13, unit=lbs, quantity=1500, unitPrice=15, produtType=COFFEE}
createTest : After Reading the Data Product{id=5, name=CREATE_ME, description=Brazilian Coffee, createdAt=2023-02-13, unit=lbs, quantity=1500, unitPrice=15, produtType=COFFEE}
```

#### Read Test Result
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Feb 13, 2023 10:26:21 PM org.hibernate.validator.internal.util.Version <clinit>
INFO: HV000001: Hibernate Validator 7.0.5.Final
[EL Info]: 2023-02-13 22:26:21.463--ServerSession(1427247001)--EclipseLink, version: Eclipse Persistence Services - 3.0.3.v202208191135
readTest: Product{id=1, name=Coffee, description=Colombian Coffee, createdAt=2023-02-13, unit=lbs, quantity=2000, unitPrice=20, produtType=COFFEE}
```

#### Update Test Result
```
------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Feb 13, 2023 10:26:21 PM org.hibernate.validator.internal.util.Version <clinit>
INFO: HV000001: Hibernate Validator 7.0.5.Final
[EL Info]: 2023-02-13 22:26:21.463--ServerSession(1427247001)--EclipseLink, version: Eclipse Persistence Services - 3.0.3.v202208191135
updateTest: After insert and before update Product{id=3, name=UPDATE_PRODUCT, description=Darjeeling Tea, createdAt=2023-02-13, unit=lbs, quantity=1000, unitPrice=25, produtType=TEA}
updateTest: After Update Product{id=3, name=UPDATE_PRODUCT, description=Darjeeling Tea, createdAt=2023-02-13, unit=lbs, quantity=1000, unitPrice=40, produtType=TEA}
```

#### Delete Test Result
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Feb 13, 2023 10:26:21 PM org.hibernate.validator.internal.util.Version <clinit>
INFO: HV000001: Hibernate Validator 7.0.5.Final
[EL Info]: 2023-02-13 22:26:21.463--ServerSession(1427247001)--EclipseLink, version: Eclipse Persistence Services - 3.0.3.v202208191135
deleteTest: Product DELETE_ME with id 7 has been inserted successfully.

```

### Screen Capture showing success JPA Tests
![image](https://user-images.githubusercontent.com/97912482/218639963-419c8c20-2275-4fc4-86db-09ad481e0b70.png)

### POJO Validation Test Results
#### Product Name Not Blank Test Result
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest
ConstraintViolationImpl{interpolatedMessage='Blank Value is not allowed in name field.', propertyPath=name, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Blank Value is not allowed in name field.'}

```
#### Future Date is not allowed for Created At Field of Product Entity
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest
ConstraintViolationImpl{interpolatedMessage='Future Date is not allowed.', propertyPath=createdAt, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Future Date is not allowed.'}

```
#### Null value cannot be assigned to the unit field of the Product Entity
```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest
ConstraintViolationImpl{interpolatedMessage='Unit can't be null.', propertyPath=unit, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Unit can't be null.'}
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s - in edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest

```

### Screen Capture showing POJO Validation Tests

![image](https://user-images.githubusercontent.com/97912482/218641503-c1ea8aa6-3d20-49b2-ab18-f0a8d15ed4a4.png)

### Summary of the Output Console shoiwng the Results of the Tests

```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Feb 13, 2023 10:44:57 PM org.hibernate.validator.internal.util.Version <clinit>
INFO: HV000001: Hibernate Validator 7.0.5.Final
[EL Info]: 2023-02-13 22:44:57.924--ServerSession(842422776)--EclipseLink, version: Eclipse Persistence Services - 3.0.3.v202208191135
readTest: Product{id=1, name=Coffee, description=Colombian Coffee, createdAt=2023-02-13, unit=lbs, quantity=2000, unitPrice=20, produtType=COFFEE}
updateTest: After insert and before update Product{id=3, name=UPDATE_PRODUCT, description=Darjeeling Tea, createdAt=2023-02-13, unit=lbs, quantity=1000, unitPrice=25, produtType=TEA}
updateTest: After Update Product{id=3, name=UPDATE_PRODUCT, description=Darjeeling Tea, createdAt=2023-02-13, unit=lbs, quantity=1000, unitPrice=40, produtType=TEA}
createTest : Before Reading the Data Product{id=5, name=CREATE_ME, description=Brazilian Coffee, createdAt=2023-02-13, unit=lbs, quantity=1500, unitPrice=15, produtType=COFFEE}
createTest : After Reading the Data Product{id=5, name=CREATE_ME, description=Brazilian Coffee, createdAt=2023-02-13, unit=lbs, quantity=1500, unitPrice=15, produtType=COFFEE}
deleteTest: Product DELETE_ME with id 7 has been inserted successfully.
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.699 s - in edu.iit.sat.itmd4515.tfnu.domain.ProductJPATest
Running edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest
ConstraintViolationImpl{interpolatedMessage='Blank Value is not allowed in name field.', propertyPath=name, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Blank Value is not allowed in name field.'}
ConstraintViolationImpl{interpolatedMessage='Future Date is not allowed.', propertyPath=createdAt, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Future Date is not allowed.'}
ConstraintViolationImpl{interpolatedMessage='Unit can't be null.', propertyPath=unit, rootBeanClass=class edu.iit.sat.itmd4515.tfnu.domain.Product, messageTemplate='Unit can't be null.'}
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.008 s - in edu.iit.sat.itmd4515.tfnu.domain.ProductValidationTest

Results:

Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

------------------------------------------------------------------------
BUILD SUCCESS
------------------------------------------------------------------------
Total time:  4.768 s
Finished at: 2023-02-13T22:44:59-06:00
------------------------------------------------------------------------

```













