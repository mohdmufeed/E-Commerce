import HistoryData.HistoryManager;

import java.util.Scanner;

public  class Main {
     public static void main(String[] args) {
         HistoryManager history = new HistoryManager();
         Scanner sc = new Scanner(System.in);
         Store store = new Store(history);
         Cart cart = new Cart(store,history);
            while(true){
                System.out.println("============= Mini E-Commerce =============");
                System.out.println();
                System.out.println("Press [ 1 ] if you are a staff ");
                System.out.println("Press [ 2 ] if you are an customer");
                System.out.println("Press [ 3 ] to get Exit ");
                System.out.print("Enter-> ");
                int choice = sc.nextInt();
                switch (choice){
                    case 1:{
                        boolean staff = true;
                        while(staff){
                            System.out.println();
                            System.out.println();
                            System.out.println("============= E-Commerce Staff =============");
                            System.out.println();
                            System.out.println("Press [ 1 ] to add a new product ");
                            System.out.println("Press [ 2 ] to add stock ");
                            System.out.println("Press [ 3 ] to remove product");
                            System.out.println("Press [ 4 ] to display all products");
                            System.out.println("Press [ 5 ] to update product's price");
                            System.out.println("Press [ 6 ] to search product by name ");
                            System.out.println("Press [ 7 ] to search product by id ");
                            System.out.println("Press [ 8 ] to get the history ");
                            System.out.println("Press [ 9 ] to Exit...");

                            System.out.print("Enter-> ");
                            int adminChoice = sc.nextInt();
                            switch (adminChoice){
                                case 1:{
                                    sc.nextLine();
                                    System.out.print("Enter product name: ");
                                    String productName = sc.nextLine();
                                    System.out.print("Enter product price: ");
                                    double productPrice = sc.nextDouble();
                                    System.out.print("Enter product quantity: ");
                                    int productQuantity = sc.nextInt();
                                    store.addNewProduct(productName,productPrice,productQuantity);
                                    break;
                                }
                                case 2:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    System.out.print("Enter Quantity: ");
                                    int productQuantity = sc.nextInt();
                                    store.addStock(productId,productQuantity);
                                    break;
                                }
                                case 3:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    store.removeProduct(productId);
                                    break;
                                }
                                case  4:{
                                    store.displayAllProducts();
                                    break;
                                }
                                case 5:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    System.out.print("Enter product's new price: ");
                                    double productPrice = sc.nextDouble();
                                    store.updateProductPrice(productId,productPrice);
                                    break;
                                }
                                case 6:{
                                    sc.nextLine();
                                    System.out.print("Enter product name: ");
                                    String productName = sc.nextLine();
                                    store.searchProductByName(productName);
                                    break;
                                }
                                case 7:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    store.searchProductById(productId);
                                    break;
                                }
                                case 8:{
                                    history.showLogs();
                                }
                                case 9:{
                                    staff = false;
                                    break;
                                }

                                default:{
                                    System.out.println("Invalid choice, Please try again");
                                }
                            }
                        }
                        break;
                    }
                    case 2:{
                        boolean consumer=true;
                        while(consumer){
                            System.out.println();
                            System.out.println();
                            System.out.println("============= Customer E-Commerce =============");
                            System.out.println();
                            System.out.println("Press [ 1 ] to add items in the cart (id & quantity) ");
                            System.out.println("Press [ 2 ] to remove items from the cart ( id ) ");
                            System.out.println("Press [ 3 ] to view cart");
                            System.out.println("Press [ 4 ] to get the total price ");
                            System.out.println("Press [ 5 ] to display all products");
                            System.out.println("Press [ 6 ] to search product by name ");
                            System.out.println("Press [ 7 ] to search product by id ");
                            System.out.println("Press [ 8 ] for Billing...");
                            System.out.println("Press [ 9 ] for Exit...");

                            System.out.print("Enter-> ");
                            int customerChoice = sc.nextInt();

                            switch (customerChoice){
                                case 1:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    System.out.print("Enter quantity: ");
                                    int productQuantity = sc.nextInt();
                                    cart.addToCart(productId,productQuantity);
                                    break;
                                }
                                case 2:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    cart.removeFromCart(productId);
                                    break;
                                }
                                case 3:{
                                    cart.viewCart();
                                    break;
                                }
                                case 4:{
                                    System.out.println("total price-> "+cart.getTotalPrice());
                                    break;
                                }
                                case 5:{
                                    store.displayAllProducts();
                                    break;
                                }
                                case 6:{
                                    sc.nextLine();
                                    System.out.print("Enter product name: ");
                                    String productName = sc.nextLine();
                                    store.searchProductByName(productName);
                                    break;
                                }
                                case 7:{
                                    System.out.print("Enter product id: ");
                                    int productId = sc.nextInt();
                                    store.searchProductById(productId);
                                    break;
                                }
                                case 8:{
                                    cart.checkout();
                                    break;
                                }
                                case 9:{
                                    consumer=false;
                                    break;
                                }
                                default: {
                                    System.out.println("Invalid choice, Please try again");
                                }
                            }

                        } break;

                    }

                    case 3:{
                        System.out.println("Exiting...");
                        return;
                    }
                    default:{
                        System.out.println("Invalid choice, try again... ");
                    }
                }
            }
     }
 }
