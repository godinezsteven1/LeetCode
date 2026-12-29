class Solution {

    /**

    constraints: 
        m, n > 0? 
        m, m >=1? 
        grid[i][j] always be '1' or '0'
        smallest and biggest grid.length and grid[i].length
        everything outside of m and n treated as '0'
        adjacency is horizontal and vertical 
        would grid[0].length == grid[1].length? 

    naive: 
        brute force 
        where we look at every square and check if its adjacent and have running min 
        well look over the same squares more then once. 

    optimal: 
        bfs + running count 

        every time we hit a 1 we run counter + bfs 

        private class Pair {
            int x 
            int y
        }

        int islandCounter = 0;
        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1') {
                    islandCounter++;
                    bfs(row, col, grid);
                }
            }
        }


        private void dfs(int row, int col, char[][] grid) {
            Queue<Pair> q = LL; 
            grid[row][col] == '0';
            q.add(Pair);

            while (!q.isEmpty()) {
                Pair cell = q.poll();
                checkNeighbors(cell.x, cell.y, q, grid);
            }
        }

        private void checkNeighbors(int x, int y, Queue<Pair> q, char[][] grid) {
            logic of checking adjacency 

            if (in grid and water) { 
                q.add new Pair this loco 
                grid[x][y] == '0';
            }
        }

    
    
    
    
     */

    private class Pair {
        int x;
        int y;
        Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public int numIslands(char[][] grid) {
        int islandCounter = 0;

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1') {
                    islandCounter++;
                    bfs(row, col, grid);
                }
            }
        }

        return islandCounter;
    }

    private void bfs(int row, int col, char[][] grid) {
        Queue<Pair> q = new LinkedList<>();
        grid[row][col] = '0';
        q.add(new Pair(row, col));

        while (!q.isEmpty()) {
            Pair cell = q.poll();
            checkNeighbours(cell.x, cell.y, q, grid);
        }
    }

    private void checkNeighbours(int x, int y, Queue<Pair> q, char[][] grid) {
        /**
             y. y  
           x o o
           x o o

         */
        // left 
        if (y - 1 >= 0 && grid[x][y - 1] == '1') {
            grid[x][y - 1] = '0';
            q.add(new Pair(x, y - 1));
        }
        // right 
        if (y + 1 < grid[0].length && grid[x][y + 1] == '1') {
            grid[x][y + 1] = '0';
            q.add(new Pair(x, y + 1));
        }
        // up 
        if (x - 1 >= 0 && grid[x - 1][y] == '1') {
            grid[x - 1][y] = '0';
            q.add(new Pair(x - 1, y));
        }
        // down 
        if (x + 1 < grid.length && grid[x + 1][y] == '1') {
            grid[x + 1][y] = '0';
            q.add(new Pair(x + 1, y));
        }
    }
}