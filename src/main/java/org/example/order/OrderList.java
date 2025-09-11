package org.example.order;



import java.util.List;

public class OrderList {
    private List<Order> orders;
    private Object pageInfo;
    private List<Object> availableStations;

    public OrderList(List<Order> orders, Object pageInfo, List<Object> availableStations) {
        this.orders = orders;
        this.pageInfo = pageInfo;
        this.availableStations = availableStations;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Object getPageInfo() {
        return pageInfo;
    }

    public List<Object> getAvailableStations() {
        return availableStations;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void setPageInfo(Object pageInfo) {
        this.pageInfo = pageInfo;
    }

    public void setAvailableStations(List<Object> availableStations) {
        this.availableStations = availableStations;
    }
}
