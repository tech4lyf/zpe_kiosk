namespace NDR_2000_Demo_Software
{
    partial class Form1
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            this.components = new System.ComponentModel.Container();
            this.groupBox2 = new System.Windows.Forms.GroupBox();
            this.label24 = new System.Windows.Forms.Label();
            this.btn_upp_flash = new System.Windows.Forms.Button();
            this.txt_upp_testdis = new System.Windows.Forms.TextBox();
            this.btn_upp_testdis = new System.Windows.Forms.Button();
            this.groupBox1 = new System.Windows.Forms.GroupBox();
            this.upper_save = new System.Windows.Forms.Button();
            this.label26 = new System.Windows.Forms.Label();
            this.txt_upp_load = new System.Windows.Forms.TextBox();
            this.label25 = new System.Windows.Forms.Label();
            this.upper_denomination = new System.Windows.Forms.ComboBox();
            this.upp_avail = new System.Windows.Forms.Label();
            this.label67 = new System.Windows.Forms.Label();
            this.label1 = new System.Windows.Forms.Label();
            this.label68 = new System.Windows.Forms.Label();
            this.cboNDPort = new System.Windows.Forms.ComboBox();
            this.groupBox3 = new System.Windows.Forms.GroupBox();
            this.label2 = new System.Windows.Forms.Label();
            this.btn_low_flash = new System.Windows.Forms.Button();
            this.txt_low_testdis = new System.Windows.Forms.TextBox();
            this.btn_low_dis = new System.Windows.Forms.Button();
            this.groupBox4 = new System.Windows.Forms.GroupBox();
            this.btn_Lower_save = new System.Windows.Forms.Button();
            this.label3 = new System.Windows.Forms.Label();
            this.txt_low_load = new System.Windows.Forms.TextBox();
            this.label4 = new System.Windows.Forms.Label();
            this.lower_denomination = new System.Windows.Forms.ComboBox();
            this.avai_low = new System.Windows.Forms.Label();
            this.label6 = new System.Windows.Forms.Label();
            this.SP_ND = new System.IO.Ports.SerialPort(this.components);
            this.groupBox5 = new System.Windows.Forms.GroupBox();
            this.label5 = new System.Windows.Forms.Label();
            this.button1 = new System.Windows.Forms.Button();
            this.txt_both = new System.Windows.Forms.TextBox();
            this.button2 = new System.Windows.Forms.Button();
            this.Lbl_status = new System.Windows.Forms.Label();
            this.label7 = new System.Windows.Forms.Label();
            this.button3 = new System.Windows.Forms.Button();
            this.groupBox2.SuspendLayout();
            this.groupBox1.SuspendLayout();
            this.groupBox3.SuspendLayout();
            this.groupBox4.SuspendLayout();
            this.groupBox5.SuspendLayout();
            this.SuspendLayout();
            // 
            // groupBox2
            // 
            this.groupBox2.BackColor = System.Drawing.Color.Transparent;
            this.groupBox2.Controls.Add(this.label24);
            this.groupBox2.Controls.Add(this.btn_upp_flash);
            this.groupBox2.Controls.Add(this.txt_upp_testdis);
            this.groupBox2.Controls.Add(this.btn_upp_testdis);
            this.groupBox2.Font = new System.Drawing.Font("Times New Roman", 9.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.groupBox2.ForeColor = System.Drawing.Color.Lavender;
            this.groupBox2.Location = new System.Drawing.Point(51, 297);
            this.groupBox2.Name = "groupBox2";
            this.groupBox2.Size = new System.Drawing.Size(303, 114);
            this.groupBox2.TabIndex = 100;
            this.groupBox2.TabStop = false;
            // 
            // label24
            // 
            this.label24.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label24.AutoSize = true;
            this.label24.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label24.ForeColor = System.Drawing.Color.Black;
            this.label24.Location = new System.Drawing.Point(29, 28);
            this.label24.Name = "label24";
            this.label24.Size = new System.Drawing.Size(131, 19);
            this.label24.TabIndex = 97;
            this.label24.Text = "Upper Test  Value ";
            // 
            // btn_upp_flash
            // 
            this.btn_upp_flash.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.btn_upp_flash.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.btn_upp_flash.ForeColor = System.Drawing.Color.Navy;
            this.btn_upp_flash.Location = new System.Drawing.Point(21, 65);
            this.btn_upp_flash.Name = "btn_upp_flash";
            this.btn_upp_flash.Size = new System.Drawing.Size(121, 36);
            this.btn_upp_flash.TabIndex = 94;
            this.btn_upp_flash.Text = "Upper Flush ";
            this.btn_upp_flash.UseVisualStyleBackColor = false;
            this.btn_upp_flash.Click += new System.EventHandler(this.btn_upp_flash_Click);
            // 
            // txt_upp_testdis
            // 
            this.txt_upp_testdis.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.txt_upp_testdis.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.txt_upp_testdis.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.txt_upp_testdis.Location = new System.Drawing.Point(176, 21);
            this.txt_upp_testdis.MaxLength = 50;
            this.txt_upp_testdis.Name = "txt_upp_testdis";
            this.txt_upp_testdis.Size = new System.Drawing.Size(103, 27);
            this.txt_upp_testdis.TabIndex = 96;
            this.txt_upp_testdis.Text = "0";
            this.txt_upp_testdis.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            this.txt_upp_testdis.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txt_upp_load_KeyPress);
            // 
            // btn_upp_testdis
            // 
            this.btn_upp_testdis.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.btn_upp_testdis.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.btn_upp_testdis.ForeColor = System.Drawing.Color.Navy;
            this.btn_upp_testdis.Location = new System.Drawing.Point(159, 65);
            this.btn_upp_testdis.Name = "btn_upp_testdis";
            this.btn_upp_testdis.Size = new System.Drawing.Size(121, 36);
            this.btn_upp_testdis.TabIndex = 95;
            this.btn_upp_testdis.Text = " Dispense";
            this.btn_upp_testdis.UseVisualStyleBackColor = false;
            this.btn_upp_testdis.Click += new System.EventHandler(this.btn_upp_testdis_Click);
            // 
            // groupBox1
            // 
            this.groupBox1.BackColor = System.Drawing.Color.Transparent;
            this.groupBox1.Controls.Add(this.upper_save);
            this.groupBox1.Controls.Add(this.label26);
            this.groupBox1.Controls.Add(this.txt_upp_load);
            this.groupBox1.Controls.Add(this.label25);
            this.groupBox1.Controls.Add(this.upper_denomination);
            this.groupBox1.Controls.Add(this.upp_avail);
            this.groupBox1.Controls.Add(this.label67);
            this.groupBox1.Font = new System.Drawing.Font("Times New Roman", 9.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.groupBox1.ForeColor = System.Drawing.Color.Blue;
            this.groupBox1.Location = new System.Drawing.Point(50, 102);
            this.groupBox1.Name = "groupBox1";
            this.groupBox1.Size = new System.Drawing.Size(303, 191);
            this.groupBox1.TabIndex = 99;
            this.groupBox1.TabStop = false;
            this.groupBox1.Text = "Upper Cassette Count";
            // 
            // upper_save
            // 
            this.upper_save.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.upper_save.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.upper_save.ForeColor = System.Drawing.Color.Navy;
            this.upper_save.Location = new System.Drawing.Point(94, 146);
            this.upper_save.Name = "upper_save";
            this.upper_save.Size = new System.Drawing.Size(121, 39);
            this.upper_save.TabIndex = 95;
            this.upper_save.Text = "Save";
            this.upper_save.UseVisualStyleBackColor = false;
            this.upper_save.Click += new System.EventHandler(this.upper_save_Click);
            // 
            // label26
            // 
            this.label26.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label26.AutoSize = true;
            this.label26.BackColor = System.Drawing.Color.Transparent;
            this.label26.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label26.ForeColor = System.Drawing.Color.Black;
            this.label26.Location = new System.Drawing.Point(45, 109);
            this.label26.Name = "label26";
            this.label26.Size = new System.Drawing.Size(89, 19);
            this.label26.TabIndex = 93;
            this.label26.Text = "Load Count";
            // 
            // txt_upp_load
            // 
            this.txt_upp_load.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.txt_upp_load.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.txt_upp_load.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.txt_upp_load.Location = new System.Drawing.Point(176, 105);
            this.txt_upp_load.MaxLength = 50;
            this.txt_upp_load.Name = "txt_upp_load";
            this.txt_upp_load.Size = new System.Drawing.Size(105, 27);
            this.txt_upp_load.TabIndex = 92;
            this.txt_upp_load.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            this.txt_upp_load.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txt_upp_load_KeyPress);
            // 
            // label25
            // 
            this.label25.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label25.AutoSize = true;
            this.label25.BackColor = System.Drawing.Color.Transparent;
            this.label25.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label25.ForeColor = System.Drawing.Color.Black;
            this.label25.Location = new System.Drawing.Point(28, 32);
            this.label25.Name = "label25";
            this.label25.Size = new System.Drawing.Size(106, 19);
            this.label25.TabIndex = 91;
            this.label25.Text = "Denomination";
            // 
            // upper_denomination
            // 
            this.upper_denomination.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.upper_denomination.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.upper_denomination.Font = new System.Drawing.Font("Rupee Foradian", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.upper_denomination.FormattingEnabled = true;
            this.upper_denomination.Items.AddRange(new object[] {
            "5",
            "10",
            "20",
            "50",
            "100",
            "500"});
            this.upper_denomination.Location = new System.Drawing.Point(177, 28);
            this.upper_denomination.Name = "upper_denomination";
            this.upper_denomination.Size = new System.Drawing.Size(103, 27);
            this.upper_denomination.TabIndex = 88;
            // 
            // upp_avail
            // 
            this.upp_avail.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.upp_avail.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.upp_avail.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.upp_avail.ForeColor = System.Drawing.Color.Black;
            this.upp_avail.Location = new System.Drawing.Point(177, 63);
            this.upp_avail.Name = "upp_avail";
            this.upp_avail.Size = new System.Drawing.Size(103, 27);
            this.upp_avail.TabIndex = 90;
            this.upp_avail.Text = "0";
            this.upp_avail.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // label67
            // 
            this.label67.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label67.AutoSize = true;
            this.label67.BackColor = System.Drawing.Color.Transparent;
            this.label67.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label67.ForeColor = System.Drawing.Color.Black;
            this.label67.Location = new System.Drawing.Point(19, 68);
            this.label67.Name = "label67";
            this.label67.Size = new System.Drawing.Size(118, 19);
            this.label67.TabIndex = 89;
            this.label67.Text = "Available Count";
            // 
            // label1
            // 
            this.label1.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label1.AutoSize = true;
            this.label1.BackColor = System.Drawing.Color.Transparent;
            this.label1.Font = new System.Drawing.Font("Book Antiqua", 15.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label1.ForeColor = System.Drawing.Color.Red;
            this.label1.Location = new System.Drawing.Point(244, 5);
            this.label1.Name = "label1";
            this.label1.Size = new System.Drawing.Size(274, 26);
            this.label1.TabIndex = 98;
            this.label1.Text = "NDR-2000-Demo Software";
            // 
            // label68
            // 
            this.label68.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label68.AutoSize = true;
            this.label68.BackColor = System.Drawing.Color.Transparent;
            this.label68.Font = new System.Drawing.Font("Times New Roman", 14.25F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label68.ForeColor = System.Drawing.Color.Orange;
            this.label68.Location = new System.Drawing.Point(310, 46);
            this.label68.Name = "label68";
            this.label68.Size = new System.Drawing.Size(92, 22);
            this.label68.TabIndex = 97;
            this.label68.Text = "COM Port";
            // 
            // cboNDPort
            // 
            this.cboNDPort.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.cboNDPort.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.cboNDPort.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.cboNDPort.FormattingEnabled = true;
            this.cboNDPort.Location = new System.Drawing.Point(304, 72);
            this.cboNDPort.Name = "cboNDPort";
            this.cboNDPort.Size = new System.Drawing.Size(102, 27);
            this.cboNDPort.TabIndex = 96;
            // 
            // groupBox3
            // 
            this.groupBox3.BackColor = System.Drawing.Color.Transparent;
            this.groupBox3.Controls.Add(this.label2);
            this.groupBox3.Controls.Add(this.btn_low_flash);
            this.groupBox3.Controls.Add(this.txt_low_testdis);
            this.groupBox3.Controls.Add(this.btn_low_dis);
            this.groupBox3.Font = new System.Drawing.Font("Times New Roman", 9.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.groupBox3.ForeColor = System.Drawing.Color.Lavender;
            this.groupBox3.Location = new System.Drawing.Point(368, 298);
            this.groupBox3.Name = "groupBox3";
            this.groupBox3.Size = new System.Drawing.Size(303, 114);
            this.groupBox3.TabIndex = 102;
            this.groupBox3.TabStop = false;
            // 
            // label2
            // 
            this.label2.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label2.AutoSize = true;
            this.label2.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label2.ForeColor = System.Drawing.Color.Black;
            this.label2.Location = new System.Drawing.Point(29, 27);
            this.label2.Name = "label2";
            this.label2.Size = new System.Drawing.Size(122, 19);
            this.label2.TabIndex = 97;
            this.label2.Text = "Lower Test value";
            // 
            // btn_low_flash
            // 
            this.btn_low_flash.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.btn_low_flash.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.btn_low_flash.ForeColor = System.Drawing.Color.Navy;
            this.btn_low_flash.Location = new System.Drawing.Point(21, 64);
            this.btn_low_flash.Name = "btn_low_flash";
            this.btn_low_flash.Size = new System.Drawing.Size(121, 36);
            this.btn_low_flash.TabIndex = 94;
            this.btn_low_flash.Text = "Lower Flush ";
            this.btn_low_flash.UseVisualStyleBackColor = false;
            this.btn_low_flash.Click += new System.EventHandler(this.btn_low_flash_Click);
            // 
            // txt_low_testdis
            // 
            this.txt_low_testdis.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.txt_low_testdis.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.txt_low_testdis.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.txt_low_testdis.Location = new System.Drawing.Point(176, 24);
            this.txt_low_testdis.MaxLength = 50;
            this.txt_low_testdis.Name = "txt_low_testdis";
            this.txt_low_testdis.Size = new System.Drawing.Size(103, 27);
            this.txt_low_testdis.TabIndex = 96;
            this.txt_low_testdis.Text = "0";
            this.txt_low_testdis.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            this.txt_low_testdis.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txt_upp_load_KeyPress);
            // 
            // btn_low_dis
            // 
            this.btn_low_dis.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.btn_low_dis.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.btn_low_dis.ForeColor = System.Drawing.Color.Navy;
            this.btn_low_dis.Location = new System.Drawing.Point(162, 64);
            this.btn_low_dis.Name = "btn_low_dis";
            this.btn_low_dis.Size = new System.Drawing.Size(121, 36);
            this.btn_low_dis.TabIndex = 95;
            this.btn_low_dis.Text = " Dispense";
            this.btn_low_dis.UseVisualStyleBackColor = false;
            this.btn_low_dis.Click += new System.EventHandler(this.btn_low_dis_Click);
            // 
            // groupBox4
            // 
            this.groupBox4.BackColor = System.Drawing.Color.Transparent;
            this.groupBox4.Controls.Add(this.btn_Lower_save);
            this.groupBox4.Controls.Add(this.label3);
            this.groupBox4.Controls.Add(this.txt_low_load);
            this.groupBox4.Controls.Add(this.label4);
            this.groupBox4.Controls.Add(this.lower_denomination);
            this.groupBox4.Controls.Add(this.avai_low);
            this.groupBox4.Controls.Add(this.label6);
            this.groupBox4.Font = new System.Drawing.Font("Times New Roman", 9.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.groupBox4.ForeColor = System.Drawing.Color.Blue;
            this.groupBox4.Location = new System.Drawing.Point(368, 101);
            this.groupBox4.Name = "groupBox4";
            this.groupBox4.Size = new System.Drawing.Size(303, 191);
            this.groupBox4.TabIndex = 101;
            this.groupBox4.TabStop = false;
            this.groupBox4.Text = "Lower Cassette Count";
            // 
            // btn_Lower_save
            // 
            this.btn_Lower_save.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.btn_Lower_save.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.btn_Lower_save.ForeColor = System.Drawing.Color.Navy;
            this.btn_Lower_save.Location = new System.Drawing.Point(101, 146);
            this.btn_Lower_save.Name = "btn_Lower_save";
            this.btn_Lower_save.Size = new System.Drawing.Size(121, 39);
            this.btn_Lower_save.TabIndex = 95;
            this.btn_Lower_save.Text = "Save";
            this.btn_Lower_save.UseVisualStyleBackColor = false;
            this.btn_Lower_save.Click += new System.EventHandler(this.btn_Lower_save_Click);
            // 
            // label3
            // 
            this.label3.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label3.AutoSize = true;
            this.label3.BackColor = System.Drawing.Color.Transparent;
            this.label3.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label3.ForeColor = System.Drawing.Color.Black;
            this.label3.Location = new System.Drawing.Point(45, 110);
            this.label3.Name = "label3";
            this.label3.Size = new System.Drawing.Size(89, 19);
            this.label3.TabIndex = 93;
            this.label3.Text = "Load Count";
            // 
            // txt_low_load
            // 
            this.txt_low_load.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.txt_low_load.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.txt_low_load.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.txt_low_load.Location = new System.Drawing.Point(176, 106);
            this.txt_low_load.MaxLength = 50;
            this.txt_low_load.Name = "txt_low_load";
            this.txt_low_load.Size = new System.Drawing.Size(105, 27);
            this.txt_low_load.TabIndex = 92;
            this.txt_low_load.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            this.txt_low_load.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txt_upp_load_KeyPress);
            // 
            // label4
            // 
            this.label4.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label4.AutoSize = true;
            this.label4.BackColor = System.Drawing.Color.Transparent;
            this.label4.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label4.ForeColor = System.Drawing.Color.Black;
            this.label4.Location = new System.Drawing.Point(28, 32);
            this.label4.Name = "label4";
            this.label4.Size = new System.Drawing.Size(106, 19);
            this.label4.TabIndex = 91;
            this.label4.Text = "Denomination";
            // 
            // lower_denomination
            // 
            this.lower_denomination.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.lower_denomination.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.lower_denomination.Font = new System.Drawing.Font("Rupee Foradian", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.lower_denomination.FormattingEnabled = true;
            this.lower_denomination.Items.AddRange(new object[] {
            "5",
            "10",
            "20",
            "50",
            "100",
            "500"});
            this.lower_denomination.Location = new System.Drawing.Point(177, 28);
            this.lower_denomination.Name = "lower_denomination";
            this.lower_denomination.Size = new System.Drawing.Size(103, 27);
            this.lower_denomination.TabIndex = 88;
            // 
            // avai_low
            // 
            this.avai_low.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.avai_low.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.avai_low.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.avai_low.ForeColor = System.Drawing.Color.Black;
            this.avai_low.Location = new System.Drawing.Point(177, 64);
            this.avai_low.Name = "avai_low";
            this.avai_low.Size = new System.Drawing.Size(103, 27);
            this.avai_low.TabIndex = 90;
            this.avai_low.Text = "0";
            this.avai_low.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // label6
            // 
            this.label6.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label6.AutoSize = true;
            this.label6.BackColor = System.Drawing.Color.Transparent;
            this.label6.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label6.ForeColor = System.Drawing.Color.Black;
            this.label6.Location = new System.Drawing.Point(19, 69);
            this.label6.Name = "label6";
            this.label6.Size = new System.Drawing.Size(118, 19);
            this.label6.TabIndex = 89;
            this.label6.Text = "Available Count";
            // 
            // SP_ND
            // 
            this.SP_ND.DataReceived += new System.IO.Ports.SerialDataReceivedEventHandler(this.SP_ND_DataReceived);
            // 
            // groupBox5
            // 
            this.groupBox5.BackColor = System.Drawing.Color.Transparent;
            this.groupBox5.Controls.Add(this.label5);
            this.groupBox5.Controls.Add(this.button1);
            this.groupBox5.Controls.Add(this.txt_both);
            this.groupBox5.Controls.Add(this.button2);
            this.groupBox5.Font = new System.Drawing.Font("Times New Roman", 9.75F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.groupBox5.ForeColor = System.Drawing.Color.Lavender;
            this.groupBox5.Location = new System.Drawing.Point(210, 418);
            this.groupBox5.Name = "groupBox5";
            this.groupBox5.Size = new System.Drawing.Size(303, 100);
            this.groupBox5.TabIndex = 103;
            this.groupBox5.TabStop = false;
            // 
            // label5
            // 
            this.label5.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label5.AutoSize = true;
            this.label5.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label5.ForeColor = System.Drawing.Color.Black;
            this.label5.Location = new System.Drawing.Point(29, 21);
            this.label5.Name = "label5";
            this.label5.Size = new System.Drawing.Size(133, 19);
            this.label5.TabIndex = 97;
            this.label5.Text = "Equally Test value";
            // 
            // button1
            // 
            this.button1.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.button1.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.button1.ForeColor = System.Drawing.Color.Navy;
            this.button1.Location = new System.Drawing.Point(21, 52);
            this.button1.Name = "button1";
            this.button1.Size = new System.Drawing.Size(121, 36);
            this.button1.TabIndex = 94;
            this.button1.Text = "Full Flush ";
            this.button1.UseVisualStyleBackColor = false;
            this.button1.Click += new System.EventHandler(this.button1_Click);
            // 
            // txt_both
            // 
            this.txt_both.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.txt_both.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.txt_both.Font = new System.Drawing.Font("Calibri", 12F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.txt_both.Location = new System.Drawing.Point(176, 18);
            this.txt_both.MaxLength = 50;
            this.txt_both.Name = "txt_both";
            this.txt_both.Size = new System.Drawing.Size(103, 27);
            this.txt_both.TabIndex = 96;
            this.txt_both.Text = "0";
            this.txt_both.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            this.txt_both.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txt_upp_load_KeyPress);
            // 
            // button2
            // 
            this.button2.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.button2.Font = new System.Drawing.Font("Times New Roman", 9.75F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.button2.ForeColor = System.Drawing.Color.Navy;
            this.button2.Location = new System.Drawing.Point(162, 52);
            this.button2.Name = "button2";
            this.button2.Size = new System.Drawing.Size(121, 36);
            this.button2.TabIndex = 95;
            this.button2.Text = " Dispense";
            this.button2.UseVisualStyleBackColor = false;
            this.button2.Click += new System.EventHandler(this.button2_Click);
            // 
            // Lbl_status
            // 
            this.Lbl_status.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.Lbl_status.AutoSize = true;
            this.Lbl_status.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.Lbl_status.ForeColor = System.Drawing.Color.Black;
            this.Lbl_status.Location = new System.Drawing.Point(424, 534);
            this.Lbl_status.Name = "Lbl_status";
            this.Lbl_status.Size = new System.Drawing.Size(0, 19);
            this.Lbl_status.TabIndex = 104;
            // 
            // label7
            // 
            this.label7.Anchor = System.Windows.Forms.AnchorStyles.Top;
            this.label7.BackColor = System.Drawing.Color.Transparent;
            this.label7.Font = new System.Drawing.Font("Segoe UI", 10.2F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label7.ForeColor = System.Drawing.Color.Black;
            this.label7.Location = new System.Drawing.Point(8, 556);
            this.label7.Name = "label7";
            this.label7.Size = new System.Drawing.Size(373, 24);
            this.label7.TabIndex = 105;
            this.label7.Text = "© All Rights Reserved, Future Techniks India Private Limited";
            this.label7.TextAlign = System.Drawing.ContentAlignment.MiddleLeft;
            // 
            // button3
            // 
            this.button3.BackColor = System.Drawing.SystemColors.GradientActiveCaption;
            this.button3.Font = new System.Drawing.Font("Times New Roman", 12F, ((System.Drawing.FontStyle)((System.Drawing.FontStyle.Bold | System.Drawing.FontStyle.Italic))), System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.button3.ForeColor = System.Drawing.Color.Red;
            this.button3.Location = new System.Drawing.Point(708, 5);
            this.button3.Name = "button3";
            this.button3.Size = new System.Drawing.Size(37, 35);
            this.button3.TabIndex = 96;
            this.button3.Text = "X";
            this.button3.UseVisualStyleBackColor = false;
            this.button3.Click += new System.EventHandler(this.button3_Click);
            // 
            // Form1
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.BackColor = System.Drawing.SystemColors.ControlDark;
            this.ClientSize = new System.Drawing.Size(754, 587);
            this.Controls.Add(this.button3);
            this.Controls.Add(this.label7);
            this.Controls.Add(this.Lbl_status);
            this.Controls.Add(this.groupBox5);
            this.Controls.Add(this.groupBox3);
            this.Controls.Add(this.groupBox4);
            this.Controls.Add(this.groupBox2);
            this.Controls.Add(this.groupBox1);
            this.Controls.Add(this.label1);
            this.Controls.Add(this.label68);
            this.Controls.Add(this.cboNDPort);
            this.FormBorderStyle = System.Windows.Forms.FormBorderStyle.None;
            this.Margin = new System.Windows.Forms.Padding(2);
            this.MaximizeBox = false;
            this.Name = "Form1";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Text = "NDR-2000";
            this.Load += new System.EventHandler(this.Form1_Load);
            this.groupBox2.ResumeLayout(false);
            this.groupBox2.PerformLayout();
            this.groupBox1.ResumeLayout(false);
            this.groupBox1.PerformLayout();
            this.groupBox3.ResumeLayout(false);
            this.groupBox3.PerformLayout();
            this.groupBox4.ResumeLayout(false);
            this.groupBox4.PerformLayout();
            this.groupBox5.ResumeLayout(false);
            this.groupBox5.PerformLayout();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.GroupBox groupBox2;
        internal System.Windows.Forms.Label label24;
        private System.Windows.Forms.Button btn_upp_flash;
        internal System.Windows.Forms.TextBox txt_upp_testdis;
        private System.Windows.Forms.Button btn_upp_testdis;
        private System.Windows.Forms.GroupBox groupBox1;
        private System.Windows.Forms.Button upper_save;
        internal System.Windows.Forms.Label label26;
        internal System.Windows.Forms.TextBox txt_upp_load;
        private System.Windows.Forms.Label label25;
        private System.Windows.Forms.ComboBox upper_denomination;
        internal System.Windows.Forms.Label upp_avail;
        internal System.Windows.Forms.Label label67;
        private System.Windows.Forms.Label label1;
        private System.Windows.Forms.Label label68;
        private System.Windows.Forms.ComboBox cboNDPort;
        private System.Windows.Forms.GroupBox groupBox3;
        internal System.Windows.Forms.Label label2;
        private System.Windows.Forms.Button btn_low_flash;
        internal System.Windows.Forms.TextBox txt_low_testdis;
        private System.Windows.Forms.Button btn_low_dis;
        private System.Windows.Forms.GroupBox groupBox4;
        private System.Windows.Forms.Button btn_Lower_save;
        internal System.Windows.Forms.Label label3;
        internal System.Windows.Forms.TextBox txt_low_load;
        private System.Windows.Forms.Label label4;
        private System.Windows.Forms.ComboBox lower_denomination;
        internal System.Windows.Forms.Label avai_low;
        internal System.Windows.Forms.Label label6;
        private System.IO.Ports.SerialPort SP_ND;
        private System.Windows.Forms.GroupBox groupBox5;
        internal System.Windows.Forms.Label label5;
        private System.Windows.Forms.Button button1;
        internal System.Windows.Forms.TextBox txt_both;
        private System.Windows.Forms.Button button2;
        internal System.Windows.Forms.Label Lbl_status;
        internal System.Windows.Forms.Label label7;
        private System.Windows.Forms.Button button3;
    }
}

