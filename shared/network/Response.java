package network;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Response implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum Status {
        SUCCESS,
        ERROR,
        UNAUTHORIZED,
        NOT_FOUND
    }
    
    private Status status;
    private String message;
    private Map<String, Object> data;
    
    public Response(Status status) {
        this.status = status;
        this.data = new HashMap<>();
    }
    
    public Response(Status status, String message) {
        this.status = status;
        this.message = message;
        this.data = new HashMap<>();
    }
    
    public Status getStatus() {
        return status;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setData(String key, Object value) {
        data.put(key, value);
    }
    
    public Object getData(String key) {
        return data.get(key);
    }
    
    public <T> T getData(String key, Class<T> type) {
        return type.cast(data.get(key));
    }
    
    public boolean isSuccess() {
        return status == Status.SUCCESS;
    }
    
    @Override
    public String toString() {
        return "Response{" +
                "status=" + status +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}
