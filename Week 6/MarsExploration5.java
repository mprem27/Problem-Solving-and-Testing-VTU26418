
public class MarsExploration5 {
    public static int marsExploration(String s) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {

        if (i % 3 == 0 && s.charAt(i) != 'S')
            count++;

        if (i % 3 == 1 && s.charAt(i) != 'O')
            count++;

        if (i % 3 == 2 && s.charAt(i) != 'S')
            count++;
    }

    return count;
}
}
