public class Personal {
    protected String namn;
    protected int månadslön;

    public Personal(String namn, int månadslön){
        this.namn = namn;
        this.månadslön = månadslön;

        if ( namn == null || namn.trim().isEmpty()) {
            throw new IllegalArgumentException("Ange giltigt namn");
            
        }

        if ( månadslön < 0) {
            throw new IllegalArgumentException("Ange giltig lön");
            
        }

    }

    public void arbeta(){
        System.out.println(namn + "arbetar");

    }

    public int getMånadslön() {
        return månadslön;
    }
    public String getNamn() {
        return namn;
    }

    public void setMånadslön(int månadslön){
        this.månadslön = månadslön;

         if ( månadslön < 0) {
            throw new IllegalArgumentException("Ange giltig lön");
            
            
        }


    }



}
