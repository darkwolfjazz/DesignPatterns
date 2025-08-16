public class BillPughSingleton {

//this implementation is thread safe and lazy loading and best approach for singleton pattern


  //step 1: make the constructor private
    private BillPughSingleton(){
        System.out.println("Constructor called");
    }
    //Step2: make an inner class which will help in lazy loading
    private static class InnerBillPughClass{
        private static final BillPughSingleton innerInstance=new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){
        return InnerBillPughClass.innerInstance;
    }


}
