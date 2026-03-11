public class vetor2 {
    public static void main(String args[]) {
        int notas[][] = new int[2][2];
        notas[0][0] = 7;
        notas[1][0] = 3;
        notas[0][1] = 6;
        notas[1][1] = 8;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                System.out.println(notas[i][j]);
            }
            System.out.println();
        }
        ;
    };
};