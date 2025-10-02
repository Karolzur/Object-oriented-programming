class LineUp {
    private char[] Musician;
    
    public LineUp(char[] n) {
        this.Musician = n;
    }
    
    public char getMusician(int i) {
        return Musician[i];
    }
    
    public String toString() {
        String Musicians = "";
        for (int i = 0; i < Musician.length; i++) {
            Musicians += Musician[i];
            Musicians += " ";
        }
        
        return Musicians.trim();
    }


}
