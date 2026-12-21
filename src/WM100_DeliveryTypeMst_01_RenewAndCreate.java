import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WM100_DeliveryTypeMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void DeliveryTypeMstRenewAndCreate(int x,int y,String DeliveryTypeNo,String DeliveryTypeCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==DeliveryTypeNo) {DeliveryTypeNo = "";}
		if(null==DeliveryTypeCd) {DeliveryTypeCd = "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,350,"Corgi00運送タイプマスタ登録・更新　WM100_DeliveryTypeMst_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00運送タイプマスタ登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtDeliveryTypeMstRt			= M100_DeliveryTypeMstRt.RtDeliveryTypeMstRt();
		
		JLabel LB_DeliveryTypeNo	= B100_FrameParts.JLabelSet(  0, 40,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColDeliveryTypeNo][3]		+":",	11,1);
		JLabel LB_DeliveryTypeCd	= B100_FrameParts.JLabelSet(  0, 65,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColDeliveryTypeCd][3]		+":",	11,1);
		JLabel LB_DeliveryTypeName	= B100_FrameParts.JLabelSet(  0, 90,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColDeliveryTypeName][3]	+":",	11,1);
		JLabel LB_EntryDate			= B100_FrameParts.JLabelSet(  0,115,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColEntryDate][3]			+":",	11,1);
		JLabel LB_UpdateDate		= B100_FrameParts.JLabelSet(  0,140,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColUpdateDate][3]			+":",	11,1);
		JLabel LB_EntryUser			= B100_FrameParts.JLabelSet(  0,165,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColEntryUser][3]			+":",	11,1);
		JLabel LB_UpdateUser		= B100_FrameParts.JLabelSet(  0,190,100,20,(String)RtDeliveryTypeMstRt[M100_DeliveryTypeMstRt.ColUpdateUser][3]			+":",	11,1);
		
		String[] TypeNoList = B100_DefaultVariable.DeliveryTypeNoList[0];	//タイプNo
		
		final JComboBox  TB_SearchDeliveryTypeNo	= B100_FrameParts.JComboBoxSet( 100, 40,100,20,TypeNoList,11);	//タイプNo
		final JTextField TB_DeliveryTypeCd			= B100_FrameParts.JTextFieldSet(100, 65,100,20,"",11,0);			//運送タイプコード
		final JTextField TB_DeliveryTypeName		= B100_FrameParts.JTextFieldSet(100, 90,150,20,"",11,0);			//運送タイプ名
		final JTextField TB_EntryDate				= B100_FrameParts.JTextFieldSet(100,115,250,20,"",11,0);			//データ登録日時
		final JTextField TB_UpdateDate				= B100_FrameParts.JTextFieldSet(100,140,250,20,"",11,0);			//データ更新日時
		final JTextField TB_EntryUser				= B100_FrameParts.JTextFieldSet(100,165,250,20,"",11,0);			//登録者コード
		final JTextField TB_UpdateUser				= B100_FrameParts.JTextFieldSet(100,190,250,20,"",11,0);			//更新者コード
		
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		if(!"".equals(DeliveryTypeNo)&& !"".equals(DeliveryTypeCd)) {
			ArrayList<String> SearchDeliveryTypeNo = new ArrayList<String>();
			ArrayList<String> SearchDeliveryTypeCd = new ArrayList<String>();
			ArrayList<String> SearchDeliveryTypeName = new ArrayList<String>();
			boolean AllSearch = false;
			
			SearchDeliveryTypeNo.add(DeliveryTypeNo);
			SearchDeliveryTypeCd.add(DeliveryTypeCd);
			
			Object[][] DeliveryTypeMstRt = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
					SearchDeliveryTypeNo,
					SearchDeliveryTypeCd,
					SearchDeliveryTypeName,
					AllSearch);
			
			if(0<DeliveryTypeMstRt.length) {
				TB_SearchDeliveryTypeNo.setSelectedIndex((int)DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColDeliveryTypeNo]-1);
				TB_DeliveryTypeCd.setText(		""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]);
				TB_DeliveryTypeName.setText(	""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColDeliveryTypeName]);
				TB_EntryDate.setText(			""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColEntryDate]);
				TB_UpdateDate.setText(			""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColUpdateDate]);
				TB_EntryUser.setText(			""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColEntryUser]);
				TB_UpdateUser.setText(			""+DeliveryTypeMstRt[0][M100_DeliveryTypeMstRt.ColUpdateUser]);
			}
		}
		
		main_fm.add(LB_DeliveryTypeNo);
		main_fm.add(LB_DeliveryTypeCd);
		main_fm.add(LB_DeliveryTypeName);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_SearchDeliveryTypeNo);
		main_fm.add(TB_DeliveryTypeCd);
		main_fm.add(TB_DeliveryTypeName);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetSearchDeliveryTypeNo = "1";
					switch(TB_SearchDeliveryTypeNo.getSelectedIndex()) {
						case 0:
							 GetSearchDeliveryTypeNo = "1";
							break;
						case 1:
							 GetSearchDeliveryTypeNo = "2";
							break;
						case 2:
							 GetSearchDeliveryTypeNo = "3";
							break;
						case 3:
							 GetSearchDeliveryTypeNo = "4";
							break;
						case 4:
							 GetSearchDeliveryTypeNo = "5";
							break;
						default:
							break;
					}
					String GetDeliveryTypeCd	= TB_DeliveryTypeCd.getText();
					String GetDeliveryTypeName	= TB_DeliveryTypeName.getText();
					
					if(null==GetSearchDeliveryTypeNo	){GetSearchDeliveryTypeNo = "";}
					if(null==GetDeliveryTypeCd			){GetDeliveryTypeCd = "";}
					if(null==GetDeliveryTypeName		){GetDeliveryTypeName = "";}
					
					GetSearchDeliveryTypeNo	= B100_TextControl.Trim(GetSearchDeliveryTypeNo);
					GetDeliveryTypeCd		= B100_TextControl.Trim(GetDeliveryTypeCd);
					GetDeliveryTypeName		= B100_TextControl.Trim(GetDeliveryTypeName);
					
					GetDeliveryTypeCd		= B100_TextControl.only1byte_String(GetDeliveryTypeCd);
					
					if(!"".equals(GetSearchDeliveryTypeNo)&&!"".equals(GetDeliveryTypeCd)&&!"".equals(GetDeliveryTypeName)) {
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						String[][] SetString = {
								 {"DeliveryTypeNo"		,"1","1",GetSearchDeliveryTypeNo}	//タイプ番号
								,{"DeliveryTypeCd"		,"1","1",GetDeliveryTypeCd}			//運送タイプコード
								,{"DeliveryTypeName"	,"1","1",GetDeliveryTypeName}		//運送タイプ名
								,{"EntryDate"			,"1","0",now_dtm}					//データ登録日時
								,{"UpdateDate"			,"1","1",now_dtm}					//データ更新日時
								,{"EntryUser"			,"1","0","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者コード
								,{"UpdateUser"			,"1","1","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者コード
						};
						
						String tgt_table = "KM0050_DELIVERY_TYPEMST";
						String[][] field_name = new String[SetString.length][3];
						String[][] entry_data = new String[1][SetString.length];
						String[] judg_field = new String[2];
						String[][] judg_data = new String[1][2];
						String TgtDB = "NYANKO";
						int non_msg_fg = 1;

						judg_field[0] = "DeliveryTypeNo";			//タイプ番号
						judg_field[1] = "DeliveryTypeCd";			//運送タイプコード

						judg_data[0][0] = GetSearchDeliveryTypeNo;	//タイプ番号
						judg_data[0][1] = GetDeliveryTypeCd;		//運送タイプコード
						
						for(int i=0;i<SetString.length;i++) {
							field_name[i][0] = SetString[i][0];
							field_name[i][1] = SetString[i][1];
							field_name[i][2] = SetString[i][2];
							entry_data[0][i] = SetString[i][3];
						}
						
						A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
						B100_DefaultVariable.DeliveryType();
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						
						WM100_DeliveryTypeMst_01_RenewAndCreate.DeliveryTypeMstRenewAndCreate(0,0,GetSearchDeliveryTypeNo,GetDeliveryTypeCd);
						
					}else {
						JOptionPane.showMessageDialog(null, "運送タイプNo・CD・名称は必須です");
					}
					
					
					RenewFg = true;
				}
			}
		});

		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_DeliveryTypeMst_00_Search.DeliveryTypeMstSearch(0, 0);
			}
		});
	}
}