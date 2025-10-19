package com.computec.computerstore.model;

import java.math.BigDecimal;

/**
 * Represents a laptop computer, extending the base {@link Equipment} class.
 * Includes laptop-specific attributes such as screen size, touchscreen capability, and number of USB ports.
 */
public class Laptop extends Equipment {

    private BigDecimal screenSize;
    private boolean touchScreen;
    private int usbPort;
    
    /**
     * Returns the screen size of the laptop in inches.
     *
     * @return the screen size
     */
    public BigDecimal getScreenSize() {
        return screenSize;
    }
    
    /**
     * Sets the screen size of the laptop.
     *
     * @param screenSize the screen size in inches
     */
    public void setScreenSize(BigDecimal screenSize) {
        this.screenSize = screenSize;
    }
    
    /**
     * Indicates whether the laptop has a touchscreen.
     *
     * @return {@code true} if the laptop supports touch input, {@code false} otherwise
     */
    public boolean isTouchScreen() {
        return touchScreen;
    }
    
    /**
     * Sets whether the laptop has a touchscreen.
     *
     * @param touchScreen {@code true} to indicate touchscreen support, {@code false} otherwise
     */
    public void setTouchScreen(boolean touchScreen) {
        this.touchScreen = touchScreen;
    }
    
    /**
     * Returns the number of available USB ports.
     *
     * @return the number of USB ports
     */
    public int getUsbPort() {
        return usbPort;
    }
    
    /**
     * Sets the number of available USB ports.
     *
     * @param usbPort the number of USB ports
     */
    public void setUsbPort(int usbPort) {
        this.usbPort = usbPort;
    }
}
