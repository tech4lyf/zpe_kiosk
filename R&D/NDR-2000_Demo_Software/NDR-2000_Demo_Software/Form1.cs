using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.IO.Ports;

namespace NDR_2000_Demo_Software
{
    public partial class Form1 : Form
    {
        int upp_dis_amount = 0, Low_dis_amount = 0, both_dis_amount = 0, notecount = 0, lowcount1 = 0, lowcount2 = 0, upcount1 = 0, upcount2 = 0, upp_denomination = 0, low_denomination = 0, checksum = 0, upp_bal,Low_bal;
        byte[] inp;
        public Form1()
        {
            InitializeComponent();
            DoubleBuffered = true;
        }

        private void Form1_Load(object sender, EventArgs e)
        {
            notecount = Convert.ToInt32(upp_avail.Text);
            cboNDPort.Items.Clear();
            var portnames = SerialPort.GetPortNames();
            foreach (var port in portnames)
            {
                cboNDPort.Items.Add(port);
            }
        }
        private void connection()
        {
            if (SP_ND.IsOpen)
                SP_ND.Close();
            SP_ND.PortName = cboNDPort.SelectedItem.ToString();
            SP_ND.BaudRate = 9600;
            SP_ND.StopBits = StopBits.One;
            SP_ND.Parity = Parity.None;
            SP_ND.DataBits = 8;
            SP_ND.ReceivedBytesThreshold = 11;
            SP_ND.Open();
        }
        private void btn_Lower_save_Click(object sender, EventArgs e)
        {
            if (!string.IsNullOrWhiteSpace(txt_low_load.Text))
            {
                notecount = Convert.ToInt32(avai_low.Text);
                notecount = notecount + Convert.ToInt32(txt_low_load.Text);
                avai_low.Text = notecount.ToString();
            }
            else
            {
                MessageBox.Show("Required Load information", "NDR2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private void upper_save_Click(object sender, EventArgs e)
        {
            if (!string.IsNullOrWhiteSpace(txt_upp_load.Text))
            {
                notecount = Convert.ToInt32(upp_avail.Text);
                notecount = notecount + Convert.ToInt32(txt_upp_load.Text);
                upp_avail.Text = notecount.ToString();
            }
            else
            {
                MessageBox.Show("Required Load information", "NDR2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private void btn_upp_testdis_Click(object sender, EventArgs e)
        {
            try
            {
                if (cboNDPort.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Comport");
                    cboNDPort.Focus();
                }
                else if (upper_denomination.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Upper Denomination Amount");
                    upper_denomination.Focus();
                }
                else
                {
                    if (!string.IsNullOrEmpty(txt_upp_testdis.Text))
                        upp_dis_amount = Convert.ToInt32(txt_upp_testdis.Text);
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);

                    if (upp_dis_amount > 0)
                    {
                        connection();
                        upp_denomination = Convert.ToInt32(upper_denomination.SelectedItem.ToString());
                        int x = upp_dis_amount / upp_denomination;
                        upcount1 = x / 10;
                        upcount2 = x % 10;
                        checksum = 4 ^ 80 ^ 2 ^ 69 ^ (48 + upcount1) ^ (48 + upcount2) ^ 3;
                        inp = new byte[] { 4, 80, 2, 69, Convert.ToByte(48 + upcount1), Convert.ToByte(48 + upcount2), 3, Convert.ToByte(checksum) };
                        SP_ND.Write(inp, 0, inp.Length);
                        Lbl_status.Text = "Please collect your cash from dispenser";
                      upp_bal= Convert.ToInt32(upp_avail.Text)-x ;
                       upp_avail.Text = upp_bal.ToString();
                    }
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show(ex.Message);
            }
        }

        private void btn_low_dis_Click(object sender, EventArgs e)
        {
            try
            {
                if (cboNDPort.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Comport");
                    cboNDPort.Focus();
                }
                else if (lower_denomination.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Lower Denomination Amount");
                    lower_denomination.Focus();
                }
                else
                {
                    if (!string.IsNullOrEmpty(txt_low_testdis.Text))
                        Low_dis_amount = Convert.ToInt32(txt_low_testdis.Text);
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
                    
                    if (Low_dis_amount > 0)
                    {
                        connection();
                        low_denomination = Convert.ToInt32(lower_denomination.SelectedItem.ToString());
                        int z = Low_dis_amount / low_denomination;
                        lowcount1 = z / 10;
                        lowcount2 = z % 10;
                        checksum = 4 ^ 80 ^ 2 ^ 85 ^ (48 + lowcount1) ^ (48 + lowcount2) ^ 3;
                        inp = new byte[] { 4, 80, 2, 85, Convert.ToByte(48 + lowcount1), Convert.ToByte(48 + lowcount2), 3, Convert.ToByte(checksum) };
                        SP_ND.Write(inp, 0,  inp.Length);
                        Lbl_status.Text = "Please collect your cash from dispenser";
                        Low_bal = Convert.ToInt32(avai_low.Text) - z;
                        avai_low.Text = Low_bal.ToString();

                    }
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show(ex.Message);
            }
        }

        public bool check_number(char kc)
        {
            string allow_chars = "0123456789";
            if (allow_chars.IndexOf(kc) != -1 | Convert.ToInt32(kc) == 8)
            {
                return false;
            }
            else
            {
                return true;
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            try
            {
                if (cboNDPort.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Comport");
                    cboNDPort.Focus();
                }
                else if (upper_denomination.SelectedIndex < 0 && lower_denomination.SelectedIndex < 0)
                {
                    MessageBox.Show("Choose the Upper and Lower Denomination Amount");
                    lower_denomination.Focus();
                    upper_denomination.Focus();
                }
                else
                {
                    if (!string.IsNullOrEmpty(txt_both.Text))
                        both_dis_amount = Convert.ToInt32(txt_both.Text);
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);

                    if (both_dis_amount > 0)
                    {
                        connection();
                        upp_denomination = Convert.ToInt32(upper_denomination.SelectedItem.ToString());
                        low_denomination = Convert.ToInt32(lower_denomination.SelectedItem.ToString());
                        int x = both_dis_amount / upp_denomination;
                        upcount1 = x / 10;
                        upcount2 = x % 10;
                        int y = both_dis_amount % upp_denomination;
                        int z = y / low_denomination;
                        lowcount1 = z / 10;
                        lowcount2 = z % 10;
                        checksum = 4 ^ 80 ^ 2 ^ 86 ^ (48 + upcount1) ^ (48 + upcount2) ^ (48 + lowcount1) ^ (48 + lowcount2) ^ 3;
                        inp = new byte[] { 4, 80, 2, 86, Convert.ToByte(48 + upcount1), Convert.ToByte(48 + upcount2), Convert.ToByte(48 + lowcount1), Convert.ToByte(48 + lowcount2), 3, Convert.ToByte(checksum) };
                        SP_ND.Write(inp, 0, inp.Length);
                        Lbl_status.Text = "Please collect your cash from dispenser";
                        upp_bal = Convert.ToInt32(upp_avail.Text) - x;
                        upp_avail.Text = upp_bal.ToString();
                        Low_bal = Convert.ToInt32(avai_low.Text) - z;
                        avai_low.Text = Low_bal.ToString();
                    }
                    else
                        MessageBox.Show("Required Dispense Amount ", "NDR-2000", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show(ex.Message);
            }
        }        

        private void txt_upp_load_KeyPress(object sender, KeyPressEventArgs e)
        {
            e.Handled = check_number(e.KeyChar);
        }

        private void button3_Click(object sender, EventArgs e)
        {
            Application.ExitThread();
        }

        private void btn_upp_flash_Click(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {

        }

        private void btn_low_flash_Click(object sender, EventArgs e)
        {

        }

        private void SP_ND_DataReceived(object sender, SerialDataReceivedEventArgs e)
        {
            int dd;
            dd = SP_ND.ReadByte();
        }

    }
}
