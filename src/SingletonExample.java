public class SingletonExample {


    private static volatile SingletonExample instance;

   //Step1: Create a private constructor
    private SingletonExample(){
        System.out.println("Constructor called");
    }

    public static  SingletonExample getInstance(){
        if(instance==null){
         synchronized (SingletonExample.class){
             if(instance==null){
                 instance=new SingletonExample();
             }
         }
        }
        return instance;
    }



}
