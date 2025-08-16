public class EagerSingletonExample {


    //Step2: static vairable banao taki class se associate hojae and make it final
    private static final EagerSingletonExample eagerInstance=new EagerSingletonExample();


    //Step1 : private constructor banao
    private EagerSingletonExample(){
        System.out.println("Constructor called");
    }

    public static EagerSingletonExample getInstance(){
        return eagerInstance; //we are not adding if(eagerInstance==null)check because object upar hi ban gaya hai.
    }


}
