package network;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Request implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum RequestType {
        LOGIN,
        LOGOUT,
        GENERATE_CERTIFICATE,
        GET_STUDENT_CERTIFICATES,
        GET_STUDENT_DETAILS,
        // Add more request types as needed
    }
    
    private RequestType type;
    private Map<String, Object> data;
    
    public Request(RequestType type) {
        this.type = type;
        this.data = new HashMap<>();
    }
    
    public RequestType getType() {
        return type;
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
    
    @Override
    public String toString() {
        return "Request{" +
                "type=" + type +
                ", data=" + data +
                '}';
    }
}
