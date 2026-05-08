import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class FormDaftarUlangMaba {

    public FormDaftarUlangMaba() {
        FormComponent();
    }
    
    public void FormComponent() {

        JFrame frameForm = new JFrame("Form Daftar Ulang Mahasiswa Baru");
        frameForm.setSize(400, 500);
        frameForm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameForm.setLocationRelativeTo(null);
        frameForm.setLayout(null);
        
        // Judul yg ditengah
        JLabel labelJudul = new JLabel("Form Daftar Ulang Mahasiswa Baru");
        labelJudul.setBounds(90, 20, 300, 20);
        frameForm.add(labelJudul);

        // Namaaaa
        JLabel labelNama = new JLabel("Nama Lengkap");
        labelNama.setBounds(30, 60, 150, 20 );
        frameForm.add(labelNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(170, 60, 180, 20);
        frameForm.add(txtNama);

        // Tannggal lahir
        JLabel labelTglLahir = new JLabel("Tanggal Lahir");
        labelTglLahir.setBounds(30, 100, 150, 20 );
        frameForm.add(labelTglLahir);

        JTextField txtTglLahir = new JTextField();
        txtTglLahir.setBounds(170, 100, 180, 20);
        frameForm.add(txtTglLahir);

        // Jenis kelaminn
        JLabel labelKelamin = new JLabel("Jenis Kelamin");
        labelKelamin.setBounds(30, 140, 150, 20 );
        frameForm.add(labelKelamin);

        JRadioButton radioLaki = new JRadioButton("Laki-laki");
        radioLaki.setBounds(170, 140, 80, 20);
        JRadioButton radioPerempuan = new JRadioButton("Perempuan");
        radioPerempuan.setBounds(250, 140, 120, 20);
        frameForm.add(radioLaki);
        frameForm.add(radioPerempuan);
        ButtonGroup groupKelamin = new ButtonGroup();
        groupKelamin.add(radioLaki);
        groupKelamin.add(radioPerempuan);

        // Nomor pendaftaran
        JLabel labelNoPend = new JLabel("Nomor Pendaftaran");
        labelNoPend.setBounds(30, 180, 150, 20 );
        frameForm.add(labelNoPend);

        JTextField txtNoPend = new JTextField();
        txtNoPend.setBounds(170, 180, 180, 20);
        frameForm.add(txtNoPend);

        // Nomor telepon
        JLabel labelNoTel = new JLabel("Nomor Telepon");
        labelNoTel.setBounds(30, 220, 150, 20 );
        frameForm.add(labelNoTel);
        
        JTextField txtNoTel = new JTextField();
        txtNoTel.setBounds(170, 220, 180, 20);
        frameForm.add(txtNoTel);

        // Alamat
        JLabel labelAlamat = new JLabel("Alamat Lengkap");
        labelAlamat.setBounds(30, 260, 150, 20 );
        frameForm.add(labelAlamat);

        JTextField txtAlamat = new JTextField();
        txtAlamat.setBounds(170, 260, 180, 50);
        frameForm.add(txtAlamat);

        // Email
        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(30, 330, 150, 20 );
        frameForm.add(labelEmail);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(170, 330, 180, 20);
        frameForm.add(txtEmail);

        // Tombol buat submit
        JButton btSubmit = new JButton("Submit");
        btSubmit.setBounds(145, 400, 100, 25);
        frameForm.add(btSubmit);


        btSubmit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String nama = txtNama.getText();
                String tglLahir = txtTglLahir.getText();
                String noPend = txtNoPend.getText();
                String noTel = txtNoTel.getText();
                String alamat = txtAlamat.getText();
                String email = txtEmail.getText();

                String jenisKelamin = "";

                if (radioLaki.isSelected()) {
                    jenisKelamin = "Laki-laki";
                } else if (radioPerempuan.isSelected()) {
                    jenisKelamin = "Perempuan";
                }

                if (nama.isEmpty() ||
                    tglLahir.isEmpty() ||
                    noPend.isEmpty() ||
                    noTel.isEmpty() ||
                    alamat.isEmpty() ||
                    email.isEmpty() ||
                    jenisKelamin.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        null,
                        "Semua data harus diisi!!!"
                    );

                } 
                
                else {
                    int pilihan = JOptionPane.showConfirmDialog(
                        null,
                        "Apakah data sudah benar?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (pilihan == JOptionPane.YES_OPTION) {
                        frameForm.setVisible(false);
                        TampilkanData(nama, tglLahir, jenisKelamin, noPend, noTel, alamat, email);
                    }
                }

            }

        });

        frameForm.setVisible(true);
    }

    public void TampilkanData(String nama, String tglLahir, String jenisKelamin, String noPend, String noTel, String alamat, String email) {

    JFrame hasil = new JFrame("Data Mahasiswa");
    hasil.setSize(400, 400);
    hasil.setLayout(null);
    hasil.setLocationRelativeTo(null);
    hasil.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Judul yg di tengah
    JLabel labelJudul = new JLabel("Data Mahasiswa Baru");
    labelJudul.setBounds(130, 20, 200, 20);
    hasil.add(labelJudul);

    // Namaaa
    JLabel labelNama = new JLabel("Nama Lengkap");
    labelNama.setBounds(30, 60, 120, 20);
    hasil.add(labelNama);

    JLabel isiNama = new JLabel(": " + nama);
    isiNama.setBounds(160, 60, 180, 20);
    hasil.add(isiNama);

    // Tanggal lahir
    JLabel labelTgl = new JLabel("Tanggal Lahir");
    labelTgl.setBounds(30, 90, 120, 20);
    hasil.add(labelTgl);

    JLabel isiTgl = new JLabel(": " + tglLahir);
    isiTgl.setBounds(160, 90, 180, 20);
    hasil.add(isiTgl);

    // Jenis kelamin
    JLabel labelJK = new JLabel("Jenis Kelamin");
    labelJK.setBounds(30, 120, 120, 20);
    hasil.add(labelJK);

    JLabel isiJK = new JLabel(": " + jenisKelamin);
    isiJK.setBounds(160, 120, 180, 20);
    hasil.add(isiJK);

    // Nomor pendaftaran
    JLabel labelNoPend = new JLabel("Nomor Pendaftaran");
    labelNoPend.setBounds(30, 150, 120, 20);
    hasil.add(labelNoPend);

    JLabel isiNoPend = new JLabel(": " + noPend);
    isiNoPend.setBounds(160, 150, 180, 20);
    hasil.add(isiNoPend);

    // Nomor telepon
    JLabel labelNoTel = new JLabel("Nomor Telepon");
    labelNoTel.setBounds(30, 180, 120, 20);
    hasil.add(labelNoTel);

    JLabel isiNoTel = new JLabel(": " + noTel);
    isiNoTel.setBounds(160, 180, 180, 20);
    hasil.add(isiNoTel);

    // Alamat
    JLabel labelAlamat = new JLabel("Alamat Lengkap");
    labelAlamat.setBounds(30, 210, 120, 20);
    hasil.add(labelAlamat);

    JLabel isiAlamat = new JLabel(": " + alamat);
    isiAlamat.setBounds(160, 210, 230, 20);
    hasil.add(isiAlamat);

    // Email
    JLabel labelEmail = new JLabel("Email");
    labelEmail.setBounds(30, 240, 120, 20);
    hasil.add(labelEmail);

    JLabel isiEmail = new JLabel(": " + email);
    isiEmail.setBounds(160, 240, 180, 20);
    hasil.add(isiEmail);

    hasil.setVisible(true);

    }

    
}
