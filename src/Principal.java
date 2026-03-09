public class Principal extends Personal {
    private String skola; 
    

    public Principal(String namn, int månadslön, String skola){
        super(namn, månadslön); 

        this.skola = skola; 

        if ( skola == null || namn.trim().isEmpty()) {
            throw new IllegalArgumentException("Ange giltig skola");
            
        }
        
    }

    public void arbeta(){
        System.out.println(namn + " styr över " + skola);

    }

}
