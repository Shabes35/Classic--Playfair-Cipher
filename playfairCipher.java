import java.util.HashSet;
import java.util.Set;

public class playfairCipher {
    char [][] Matrix = new char[5][5];
    playfairCipher(String key){
        if(key==null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key can't be empty or just whitespaces...");
        }
        generateMatrix(key);
    }
    private void generateMatrix(String key ){
        key=key.toUpperCase().replaceAll("[^A-Z]", "").replace("J","I");
        Set<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        for(char c : key.toCharArray()){
            if(!set.contains(c)) {
                set.add(c);
                sb.append(c);
            }
        }
        for(char c ='A'; c<='Z';c++){
            if(!set.contains(c) && c!='J'){
                sb.append(c);
            }
        }
        for( int i=0;i<25;i++){
            Matrix[i/5][i%5]=sb.charAt(i);
        }
    }
    public String encrypt(String pt){
        if(pt==null || pt.trim().isEmpty()) {
            throw new IllegalArgumentException("PlainText  can't be empty or just whitespaces...");
        }
        StringBuilder sb = new StringBuilder();
        pt= textPreprocess(pt);
        for(int i =0;i< pt.length();i+=2){
            int [] aPos=findPosition(pt.charAt(i));
            int [] bPos = findPosition((pt.charAt(i+1)));
            if(aPos[0] ==bPos[0]){
                sb.append(Matrix[aPos[0]][(aPos[1]+1)%5]);
                sb.append(Matrix[bPos[0]][(bPos[1]+1)%5]);
            }else if(aPos[1] == bPos[1]){
                sb.append(Matrix[(aPos[0]+1)%5][aPos[1]]);
                sb.append(Matrix[(bPos[0]+1)%5][bPos[1]]);
            }else {
                sb.append(Matrix[aPos[0]][bPos[1]]);
                sb.append(Matrix[bPos[0]][aPos[1]]);
            }

        }
        return sb.toString();
    }
    private String decrypt(String ct) {
        if(ct==null || ct.trim().isEmpty()) {
            throw new IllegalArgumentException("CipherText can't be empty or just whitespaces...");
        }
        StringBuilder sb = new StringBuilder();

        for(int i =0;i< ct.length();i+=2){
            int [] aPos=findPosition(ct.charAt(i));
            int [] bPos = findPosition(ct.charAt(i+1));
            if(aPos[0] ==bPos[0]){
                sb.append(Matrix[aPos[0]][(aPos[1]+4)%5]);
                sb.append(Matrix[bPos[0]][(bPos[1]+4)%5]);
            }else if(aPos[1] == bPos[1]){
                sb.append(Matrix[(aPos[0]+4)%5][aPos[1]]);
                sb.append(Matrix[(bPos[0]+4)%5][bPos[1]]);
            }else {
                sb.append(Matrix[aPos[0]][bPos[1]]);
                sb.append(Matrix[bPos[0]][aPos[1]]);
            }

        }

        return sb.toString();

    }
    private int [] findPosition(char c){
        for(int i=0;i<5;i++){
            for (int j=0;j<5;j++){
                if(Matrix[i][j]==c) return new int [] {i,j};
            }
        }
        throw new IllegalArgumentException("Character "+c+ "not found in matrix...");
    }
    public void PrintMatrix(){
        System.out.println();
        for(int i=0;i<5;i++){
            for (int j=0;j<5;j++){
                System.out.print( Matrix[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private String textPreprocess(String pt){
        pt= pt.toUpperCase().replaceAll("[^A-Z]","").replace('J','I');
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<pt.length();i++){
            char a= pt.charAt(i);
            char b=i+1<pt.length()?pt.charAt(i+1):'X';
            sb.append(a);
            if(a==b){
                sb.append('X');
                i++;
            }else {
                sb.append(b);
                i++;
            }
        }
        return sb.toString();
    }

    public static void main (String [] args) {

        try {
            playfairCipher cipher = new playfairCipher("Keyword");
            cipher.PrintMatrix();
            String ct = cipher.encrypt("Plain text message!..");
            System.out.println("Encrypted Message : "+ct);
            String pt = cipher.decrypt(ct);
            System.out.println("Decrypted Message  : "+pt );
        }
        catch (IllegalArgumentException e){
            System.err.println("Input error : " +e.getMessage());

        }catch (Exception e){
            System.err.println("Unexpected error : "+ e.getMessage());
        }

    }


}
