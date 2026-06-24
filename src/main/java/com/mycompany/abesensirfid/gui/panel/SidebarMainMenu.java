package com.mycompany.abesensirfid.gui.panel;

import com.mycompany.abesensirfid.gui.AdminPage;
import com.mycompany.abesensirfid.gui.AttendancePage;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

/**
 * Komponen Sidebar Navigasi Utama Aplikasi - Edisi Coffee Shop Tema
 * @author ADVAN / Panji
 */
public class SidebarMainMenu extends JPanel {

    // Palet Warna Kustom Tema Coffee Shop (Warm & Cozy)
    private final Color SIDEBAR_BG    = new Color(44, 34, 30);   // Dark Espresso Brown (Latar belakang utama)
    private final Color MENU_BG       = new Color(62, 49, 43);   // Roasted Coffee Beans (Header Accordion)
    private final Color SUBMENU_BG    = new Color(34, 25, 21);   // Deep Charcoal Coffee (Kondisi dasar menu)
    private final Color HOVER_BG      = new Color(141, 110, 99); // Milk Latte / Warm Taupe (Saat kursor bersentuhan)
    private final Color ACTIVE_BG     = new Color(109, 76, 65);  // Caramel Brown (Menu yang sedang aktif dipilih)
    private final Color TEXT_COLOR    = new Color(245, 245, 220); // Cream / Warm Beige (Warna teks agar kontras)

    private JButton activeButton = null;

    public SidebarMainMenu() {
        this.setPreferredSize(new Dimension(260, 0));
        this.setBackground(SIDEBAR_BG);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // 1. DATA MASTER SECTION (Menu "Akun Aplikasi" sudah dihapus)
        this.add(createAccordion(
                "Data Master",
                new String[]{"Karyawan", "Shift & Jadwal"}
        ));
        // 3. KEHADIRAN & SHIFT SECTION
        this.add(createAccordion(
                "Kehadiran & Shift",
                new String[]{"KiosK Absensi", "Log Kehadiran", "Rekap Shift"}
        ));

        // 4. SETTINGS SECTION
        this.add(createAccordion(
                "Settings",
                new String[]{"General" ,"Security"}
        ));

        this.add(Box.createVerticalGlue());
    }

    private JPanel createAccordion(String title, String[] menus) {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(SIDEBAR_BG);

        // HEADER BUTTON (Accordion Utama)
        JButton header = new JButton(title);
        header.setFocusPainted(false);
        header.setBackground(MENU_BG);
        header.setForeground(TEXT_COLOR);
        header.setBorder(new EmptyBorder(15, 15, 15, 15));
        header.setHorizontalAlignment(SwingConstants.LEFT);
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        header.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // BODY PANEL (Tempat sub-menu bernaung)
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(SIDEBAR_BG);

        for (String menu : menus) {
            JButton btn = new JButton(menu);
            btn.setFocusPainted(false);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
            btn.setBackground(SUBMENU_BG);
            btn.setForeground(TEXT_COLOR);
            btn.setBorder(new EmptyBorder(10, 20, 10, 10));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // EFFECT HOVER MOUSE
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    if (activeButton != btn) {
                        btn.setBackground(HOVER_BG);
                    }
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (activeButton != btn) {
                        btn.setBackground(SUBMENU_BG);
                    }
                }
            });

            // ACTION LISTENER KLIK TOMBOL
            btn.addActionListener(e -> {
                switch (menu) {
                    case "Karyawan":
                        showPage(new KaryawanPanel());
                        break;
                    case "Log Kehadiran":
                        showPage(new LogKehadiranPanel());
                        break;
                    case "KiosK Absensi":
                        showPage(new AttendancePage());
                        break;
                    case "Security":
                        showPage(new SettingsSecurity());
                        break;
                    case "Shift & Jadwal":
                        showPage(new ShiftJadwalPanel());
                        break;
                    case "Rekap Shift":
                        showPage(new RekapShiftPanel());
                        break;
                    case "General":
                        showPage(new SettingsGeneral());
                        break;
                    default:
                        showPage(null); // Menu operasional lainnya menyusul
                        break;
                }
                
                // RESET OLD ACTIVE BUTTON BACK TO BASE
                if (activeButton != null) {
                    activeButton.setBackground(SUBMENU_BG);
                }
                
                // SET NEW ACTIVE BUTTON BACKGROUND
                activeButton = btn;
                btn.setBackground(ACTIVE_BG);
            });

            body.add(btn);
        }

        // DEFAULT COLLAPSE (Sembunyikan menu saat pertama kali dibuka)
        body.setVisible(false);

        header.addActionListener(e -> {
            body.setVisible(!body.isVisible());
            container.revalidate();
            container.repaint();
        });

        container.add(header);
        container.add(body);

        return container;
    }

    private void showPage(Component comp) {
        if (comp == null) {
            return;
        }

        // Alur aman pengganti Switch Pattern Matching Java lama
        if (comp instanceof JPanel) {
            JPanel pnl = (JPanel) comp;
            AdminPage.appContentPane.removeAll();
            AdminPage.appContentPane.add(pnl, BorderLayout.CENTER);
            
            AdminPage.appContentPane.revalidate();
            AdminPage.appContentPane.repaint();
        } else if (comp instanceof JFrame) {
            JFrame frm = (JFrame) comp;
            JFrame mainFrame = (JFrame) SwingUtilities.getWindowAncestor(SidebarMainMenu.this);
            if (mainFrame != null) {
                mainFrame.dispose();
            }                
            
            frm.setExtendedState(Frame.MAXIMIZED_BOTH);
            frm.setVisible(true);
        }
    }
}