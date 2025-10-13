public class elev {
        String Namn;    
        String Personnummer;
        String Email;
        String Mobilnummer;
        String Klass;
        String Program;

        public elev(String Namn, String Personnummer, String Email, String mobilnummer, String klass, String Program) {
        this.Namn = Namn;
        this.Personnummer = Personnummer;
        this.Email = Email;
        this.Mobilnummer = Mobilnummer;
        this.Klass = klass;
        this.Program = Program;
    }
        public void skrivUtInfo() {
        System.out.println("Elevinfo:");
        System.out.println("Namn: " + Namn);
        System.out.println("Personnummer: " + Personnummer);
        System.out.println("Email: " + Email);
        System.out.println("Mobilnummer: " + Mobilnummer);
        System.out.println("Klass: " + Klass);
        System.out.println("Program: " + Program);
    }
}
