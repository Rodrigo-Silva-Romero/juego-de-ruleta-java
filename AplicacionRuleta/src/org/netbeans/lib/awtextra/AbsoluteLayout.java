package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.LayoutManager2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class AbsoluteLayout implements LayoutManager2, Serializable {

    private final Map<Component, AbsoluteConstraints> constraintsByComponent = new HashMap<>();

    @Override
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints instanceof AbsoluteConstraints absoluteConstraints) {
            constraintsByComponent.put(comp, absoluteConstraints);
            return;
        }

        constraintsByComponent.put(comp, new AbsoluteConstraints(0, 0));
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return preferredLayoutSize(target);
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0.0f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0.0f;
    }

    @Override
    public void invalidateLayout(Container target) {
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
        constraintsByComponent.put(comp, new AbsoluteConstraints(0, 0));
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraintsByComponent.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return calculateLayoutSize(parent);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return calculateLayoutSize(parent);
    }

    @Override
    public void layoutContainer(Container parent) {
        for (Component component : parent.getComponents()) {
            AbsoluteConstraints constraints = constraintsByComponent.get(component);

            if (constraints == null) {
                Dimension preferredSize = component.getPreferredSize();
                component.setBounds(0, 0, preferredSize.width, preferredSize.height);
                continue;
            }

            Dimension preferredSize = component.getPreferredSize();
            int width = constraints.getWidth() >= 0 ? constraints.getWidth() : preferredSize.width;
            int height = constraints.getHeight() >= 0 ? constraints.getHeight() : preferredSize.height;
            component.setBounds(constraints.getX(), constraints.getY(), width, height);
        }
    }

    private Dimension calculateLayoutSize(Container parent) {
        int maxWidth = 0;
        int maxHeight = 0;

        for (Component component : parent.getComponents()) {
            AbsoluteConstraints constraints = constraintsByComponent.get(component);
            Dimension preferredSize = component.getPreferredSize();

            int x = constraints != null ? constraints.getX() : 0;
            int y = constraints != null ? constraints.getY() : 0;
            int width = constraints != null && constraints.getWidth() >= 0 ? constraints.getWidth() : preferredSize.width;
            int height = constraints != null && constraints.getHeight() >= 0 ? constraints.getHeight() : preferredSize.height;

            maxWidth = Math.max(maxWidth, x + width);
            maxHeight = Math.max(maxHeight, y + height);
        }

        return new Dimension(maxWidth, maxHeight);
    }
}
