public class FileCacheEntry{
    private String content;
    private long lastReadTime;
    private long lastModifiendTimeAtRead;
    public FileCacheEntry(String content, long lastReadTime, long lastModifiendTimeAtRead){
        this.content=content;
        this.lastReadTime=lastReadTime;
        this.lastModifiendTimeAtRead=lastModifiendTimeAtRead;
    }
}