package com.raven.component;

import com.raven.event.EventMenu;
import com.raven.event.EventMenuCallBack;
import com.raven.event.EventMenuSelected;
import com.raven.model.Model_Menu;
import com.raven.shadow.ShadowBorder;
import com.raven.swing.PanelShadow;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;

public class Menu extends PanelShadow {

    private int selectedIndex = -1;
    private double menuTarget;
    private double menuLastTarget;
    private double currentLocation;
    private BufferedImage selectedImage;
    private Animator animator;
    private EventMenuCallBack callBack;
    private EventMenu event;

    public Menu() {
        initComponents();
        init();
    }

    private void init() {
        setRadius(20);
        initData();
        listMenu.addEventSelectedMenu(new EventMenuSelected() {
            @Override
            public void menuSelected(int index, EventMenuCallBack callBack) {
                if (!animator.isRunning()) {
                    if (index != selectedIndex) {
                        Menu.this.callBack = callBack;
                        selectedIndex = index;
                        menuTarget = selectedIndex * 40 + listMenu.getY();
                        animator.start();
                    }
                }
            }
        });
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                currentLocation = (menuTarget - menuLastTarget) * fraction;
                currentLocation += menuLastTarget;
                repaint();
            }

            @Override
            public void end() {
                menuLastTarget = menuTarget;
                callBack.call(selectedIndex);
                if (event != null) {
                    event.menuIndexChange(selectedIndex);
                }
            }
        };
        animator = new Animator(300, target);
        animator.setResolution(1);
        animator.setAcceleration(0.5f);
        animator.setDeceleration(0.5f);
    }

    public void setSelectedIndex(int index) {
        selectedIndex = index;
        menuTarget = selectedIndex * 40 + listMenu.getY();
        menuLastTarget = menuTarget;
        currentLocation = menuLastTarget;
        listMenu.selectedIndex(index);
        repaint();
    }

    private void initData() {
        listMenu.setFixedCellHeight(40); 
        listMenu.addItem(new Model_Menu("1", "Dashboard", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("2", "Data Karyawan", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("3", "Riwayat Transaksi", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("4", "Data Layanan", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("5", "Stok Barang", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("6", "Barang Masuk", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("7", "RB Masuk", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("8", "RB Keluar", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("2", "Absensi Karyawan", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("3", "Menu Diskon", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("11", "Logout", Model_Menu.MenuType.MENU));
        listMenu.addItem(new Model_Menu("", "", Model_Menu.MenuType.EMPTY));
    }

    private void createImage() {
        int width = getWidth() - 30; // Lebar shadow mengikuti lebar sidebar
    int height = 40; // Tinggi shadow mengikuti tinggi item menu
    selectedImage = ShadowBorder.getInstance().createShadowOut(width, height, 8, 8, new Color(242, 246, 253));
}

    @Override
    public void setBounds(int i, int i1, int i2, int i3) {
        super.setBounds(i, i1, i2, i3);
        createImage();
    }

    @Override
    protected void paintComponent(Graphics grphcs) {
        super.paintComponent(grphcs);
        if (selectedIndex >= 0) {
            grphcs.drawImage(selectedImage, 15, (int) currentLocation, null);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        profile1 = new com.raven.component.Profile();
        listMenu = new com.raven.swing.ListMenu<>();

        setBackground(new java.awt.Color(61, 192, 192));

        listMenu.setBackground(new java.awt.Color(159, 239, 239));
        listMenu.setOpaque(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(profile1, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
            .addComponent(listMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(profile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(listMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    public void addEvent(EventMenu event) {
        this.event = event;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.ListMenu<String> listMenu;
    private com.raven.component.Profile profile1;
    // End of variables declaration//GEN-END:variables
}
