import java.util.HashSet;
import java.util.Set;

public class Solution {

    public static void main(String[] args) {
        System.out.println(isPathCrossing("NESWW"));

    }

    public static boolean isPathCrossing(String path) {

        final int pathLength = path.length();

        Set<Position> coords = new HashSet<>();

        int x = 0;

        int y = 0;

        coords.add(new Position(x, y));

        for(int i = 0; i < pathLength; i++) {

            char currentLetter = path.charAt(i);

            switch (currentLetter) {
                case 'N':
                    y++;
                    break;
                case 'S':
                    y--;
                    break;
                case 'W':
                    x--;
                    break;
                case 'E':
                    x++;
                    break;
                default:
                    break;
            }

            if(!coords.add(new Position(x, y))) return true;

        }

        return false;

    }


    public static class Position {

        private int x = 0;

        private int y = 0;

        Position(int x, int y) {

            this.x = x;
            this.y = y;

        }

        void setX(int x) { this.x = x; }

        int getX(){ return this.x; }

        void setY(int y){ this.y = y; }

        int getY(){ return this.y; }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + x;
            result = prime * result + y;
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            Position other = (Position) obj;
            if (x != other.x)
                return false;
            if (y != other.y)
                return false;
            return true;
        }

    }

} 

