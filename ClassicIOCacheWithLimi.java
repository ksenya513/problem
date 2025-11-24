import java.io.IOException;
import java.util.*;

public class ClassicIOCacheWithLimi{
    private Map<String, FileCacheEntry> cache;
    private int maxSize;
    public ClassicIOCacheWithLimi(Map<String, FileCacheEntry> cache, int maxSize){
        this.cache=cache;
        this.maxSize=maxSize;
    }
    public void ClassicIOCacheWithLimit(int maxSize){
        this.cache=new HashMap<>();
        this.maxSize=maxSize;
    }
    public void ClassicIOCacheWithLimit(){
        ClassicIOCacheWithLimit(100);
    }
    String readFile(String filePath) throws IOException{
        
    }

}