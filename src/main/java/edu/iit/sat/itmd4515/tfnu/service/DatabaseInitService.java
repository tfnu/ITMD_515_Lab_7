/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import edu.iit.sat.itmd4515.tfnu.domain.Customer;
import edu.iit.sat.itmd4515.tfnu.domain.OrderDetail;
import edu.iit.sat.itmd4515.tfnu.domain.OrderType;
import edu.iit.sat.itmd4515.tfnu.domain.Orders;
import edu.iit.sat.itmd4515.tfnu.domain.Product;
import edu.iit.sat.itmd4515.tfnu.domain.ProductType;
import edu.iit.sat.itmd4515.tfnu.domain.Supplier;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Startup
@Singleton
public class DatabaseInitService {

    private static final Logger LOG = Logger.getLogger(DatabaseInitService.class.getName());

//    @PersistenceContext(name ="itmd4515")
//    private EntityManager manager;
    @EJB
    private ProductService productService;
    @EJB
    private CustomerService customerService;
    @EJB
    private SupplierService supplierService;
    @EJB
    private OrdersService ordersService;
    @EJB
    private OrderDetailService orderDetailService;

    public DatabaseInitService() {
        // We should not put our code in the constructor.
        // We won't be instantiating the DatabaseInitService(). So we don't put our code in it.
    }

    @PostConstruct
    private void postConstruct() {
        LOG.info("DatabaseInitService.postConstruct");

        //// Notes:  Reltionships between the entities from the perspective of the Owning side.
        //   Product Entity: 
        //   Product is the Entity in the Inventory schema that does not own any Entity. So it can be created independently.
        //   Orders Entity:
        //   Orders Entity has a @ManyToOne bi-directional relationship with Customer Entity. Orders is Owning side and Customer is the Inverse side. 
        //   Orders Entity has a @ManyToOne uni-directional rleationship with the Product Entity. Orders is Owning side and Product is the Inverse side.
        //   OrderDetail Entity:
        //   OrderDetail Entity has a @OneToOne uni-directional relationship with the Orders Entity. OrderDetail is the Owning side and Orders is the Inverse side.
        //   Customer Entity:
        //   Customer Entity has a @ManyToMany bi-directional relationship with the Product Entity. Customer is the Owning side and Product is the Inverse side.   
        //   Supplier Entity:
        //   Supplier Entity has a @ManyToMany bi-directional relationship with the Product Entity. Suplier is the Owning side and Product is the Inverse side.
        // #####   Sequence of the Entity creation to create a Minimum Viable DB (Atleast One row in all tables) having data for all the entities is:
        // #####   Steps to create the Minimum Viable Database satisfying all the uni-directional as well bi-directional relationships. 
        // 1.   Create an Instance of Product Entity and since it does not own any Entity. Go ahead and persist it into db.
        // 2.   Create an instance of Customer Entity; Do not persist it as we have to statisfy the uni/bi-directional relationship first.
        // 3.   Create an instance of Orders Entity; Do not persist it yet.
        // 4.   Create an instance of OrderDetail Entity; Do not persist it yet.
        // 5.   Set the order attribute of OrderDetails instance created in step #4 with the instance of Orders Entity created in step #3.
        // #### Step #6 will satisfy the uni-directional @OneToOne relationship between OrderDetails (Owning side) and Orders (Inverse side).
        // 6.   Create an arrayList of the type Orders an add the instance of Orders Entity created in step #3.
        // 7.   Set the orders attribute of instance of Customer Entity created in step #2 with arrayList object created in step #6.
        // 8.   Invoke the addCustomer helper method with the instance of Orders Entity created in step #3.
        // #### Step #8 will satisfy bi-directional @ManyToOne relationship between Orders(Owning side) Entity and Customer(Inverse side) entity.
        // 9.   Invoke the addProduct helper method with the instance of Customer Entity created in step #2.
        // #### Step #9 will satisfy the bi-directional @ManyToMany relationship between Customer(Owning side) Entity and Product(Inverse side) entity.
        // 10.  In order to Capture the Supplier details of the product. Create an instance of the Supplier Entity.
        // 11.  Invoke the addProduct helper method with the instance of Supplier Entity created in step #10.
        // #### Step #11 will satisfy the bi-directional @ManyToMany relationship between Supplier(Owning side) Entity and Product(Inverse side) entity.
        // 12.  Call OrdersService::create() passing the instance of Orders Entity created in step #3.
        // 13.  Call OrderDetailService::create() passing the instance of OrderDetail Entity created in step #4.
        // 14.  Call CustomerService::create() passing the instance of Customer Entity created in step #2.
        // 15.  Call SupplierService::create() passing the instance of Supplier Entity created in step #10.
        // Following these 15 steps will enable the Minimum Viable DB ensuring at least 1 row in all the Tables and relationship tables as well.
        // Init our sample data.
        // First Step: Create entities that do not own relationships.

        
        // Placing a new Order using the Helper Methods
        // Creating new Customers
        Customer customer1 = new Customer("CUSTOMER ONE", "tfnu@hawk.iit.edu");
        Customer customer2 = new Customer("CUSTOMER TWO", "swilson@hawk.iit.edu");
        Customer customer3 = new Customer("CUSTOMER THREE", "ckent@hawk.iit.edu");

        // Creating new Products
        Product product1 = new Product("COLOMBIAN COFFEE", "Colombian Coffee", LocalDate.now(), "lbs", 20, new BigDecimal(20.00), ProductType.COFFEE);
        Product product2 = new Product("DARJEELING TEA", "Darjeeling Tea", LocalDate.now(), "lbs", 30, new BigDecimal(15.00), ProductType.TEA);
        Product product3 = new Product("ALL PURPOSE FLOUR", "All Purpose Flour", LocalDate.now(), "lbs", 25, new BigDecimal(5.00), ProductType.FLOUR);

        // Capturing the Supplier Details of the products
        Supplier supplier1 = new Supplier("COFFE RETAILER", "tOdinson@hawk.iit.edu");
        Supplier supplier2 = new Supplier("TEA RETAILER", "bWayne@hawk.iit.edu");
        Supplier supplier3 = new Supplier("FLOUR RETAILER", "bAllen@hawk.iit.edu");

        OrderDetail orderDetail1 = new OrderDetail(new BigDecimal(10.00), new BigDecimal(540.00));
        Orders order1 = new Orders(LocalDate.of(2023, 3, 12), LocalTime.MIN, OrderType.LARGE);
        List<Orders> orderList = new ArrayList<>();
        orderList.add(order1);
        customer1.setOrders(orderList);
        orderDetail1.setOrder(order1);
        order1.buildOrder(customer1, product2);
        // Adding the supplier details
        supplier1.addProduct(product1);

        OrderDetail orderDetail2 = new OrderDetail(new BigDecimal(10.00), new BigDecimal(405.00));
        Orders order2 = new Orders(LocalDate.of(2023, 11, 12), LocalTime.of(10, 30), OrderType.LARGE);
        List<Orders> orderList2 = new ArrayList<>();
        orderList2.add(order2);
        customer2.setOrders(orderList2);
        orderDetail2.setOrder(order2);
        order2.buildOrder(customer2, product2);
        // Adding the supplier details in the mix.
        supplier2.addProduct(product2);

        OrderDetail orderDetail3 = new OrderDetail(new BigDecimal(10.00), new BigDecimal(112.50));
        Orders order3 = new Orders(LocalDate.of(2023, 9, 12), LocalTime.of(10, 30), OrderType.BULK);
        List<Orders> orderList3 = new ArrayList<>();
        orderList3.add(order3);
        customer3.setOrders(orderList3);
        orderDetail3.setOrder(order3);
        order3.buildOrder(customer3, product3);
        // Adding supplier details in the mix
        supplier3.addProduct(product3);

        // Persisting the Owning Sides
        productService.create(product1);
        productService.create(product2);
        productService.create(product3);

        customerService.create(customer1);
        customerService.create(customer2);
        customerService.create(customer3);

        orderDetailService.create(orderDetail1);
        orderDetailService.create(orderDetail2);
        orderDetailService.create(orderDetail3);

        // Persisting the Orders
        ordersService.create(order1);
        ordersService.create(order2);
        ordersService.create(order3);

        // Persisting the Suppliers
        supplierService.create(supplier1);
        supplierService.create(supplier2);
        supplierService.create(supplier3);

        // Write output of Persistent Sample Data - Also Navigating Relationships.

        for( Customer c : customerService.findAll()){
            LOG.info(c.toString());
            
            for( Product p : c.getProducts()){
                LOG.info("\t"+ p.toString()); 
                
                for(Supplier s : p.getSuppliers()){
                   LOG.info("\t\t"+ s.toString());
                }
            }
            
            for (Orders o : c.getOrders()){
                LOG.info("\t\t"+ o.toString());
            }
            
        }

        
        // Printing the Order Details and getting the Order and Customer and Product Information from it.
        for( OrderDetail od : orderDetailService.findAll()){
        
              LOG.info("\t"+ od.toString());
              LOG.info("\t\t"+ od.getOrder());
              LOG.info("\t\t\t"+ od.getOrder().getCustomer());
              LOG.info("\t\t\t"+ od.getOrder().getProduct());
              
              
        }
    }

}
