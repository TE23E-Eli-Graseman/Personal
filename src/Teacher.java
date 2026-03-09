public class Teacher extends Personal {

    private String ämne;
    private int antal_klasser;

    public Teacher(String namn, int månadslön, String ämne) {
        super(namn, månadslön);

        this.ämne = ämne;
        this.antal_klasser = antal_klasser;

        if (ämne == null || namn.trim().isEmpty()) {
            throw new IllegalArgumentException("Ange klass");

        }

    
    }

    public void add_klass(){
        System.out.println(antal_klasser = antal_klasser + 1 );
    }

    public void arbeta(){
        System.out.println(namn + " undervisarr i " + ämne + " med " + antal_klasser + " klasser ");
    }

    public void remove_klass(){
        System.out.println( antal_klasser);


    }

}
