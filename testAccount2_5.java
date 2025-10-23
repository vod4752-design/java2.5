public class testAccount2_5 {
        public static void main(String[] args) {
            Customer2_5 c1 = new Customer2_5(88, "Tan Ah Teck", 'm');
            System.out.println(c1);
            System.out.println(c1.getId());
            System.out.println(c1.getName());
            System.out.println(c1.getGender());

            Account2_5 a1 = new Account2_5(9999, c1, 88.8);
            System.out.println(a1);
            System.out.println(a1.getCustomer());
            System.out.println(a1.getCustomerName());
            System.out.println(a1.getBalance());

            a1.deposit(100.0);
            System.out.println(a1);
            a1.withdraw(50.0);
            System.out.println(a1);
            a1.withdraw(300.0);
        }
    }


