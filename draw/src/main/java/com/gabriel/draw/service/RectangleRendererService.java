package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;

import java.awt.*;
public class RectangleRendererService implements RendererService{
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle rectangle = (Rectangle) shape;
        g.setColor(shape.getColor());
        g.setXORMode(Color.WHITE);
        g.drawRect(Math.min(rectangle.getLocation().x, rectangle.getEnd().x), Math.min(rectangle.getLocation().y, rectangle.getEnd().y), Math.abs(rectangle.getEnd().x-rectangle.getLocation().x), Math.abs(rectangle.getEnd().y-rectangle.getLocation().y));
    }
}