import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class WM100_LocationMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void LocationMstRenewAndCreate(int x,int y,String TgtClCd,String TgtWhCd,String TgtLoc) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,500,"Corgi00ロケーションマスタ登録・修正　WM100_LocationMst_01_RenewAndCreate","");
		JLabel userinfo 	= B100_FrameParts.UserInfo();
		JButton exit_btn 	= B100_FrameParts.ExitBtn();
		JButton entry_btn 	= B100_FrameParts.EntryBtn();

		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00ロケーションマスタ登録・修正.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtLocationMstRt			= M100_LocationMstRt.RtLocationMstRt();
		
		JLabel LB_ClCd			= B100_FrameParts.JLabelSet(  0, 50,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColClCd][3]			+":"	,11,1);
		JLabel LB_WhCd			= B100_FrameParts.JLabelSet(  0, 75,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColWhCd][3]			+":"	,11,1);
		JLabel LB_Loc			= B100_FrameParts.JLabelSet(  0,100,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColLoc][3]			+":"	,11,1);
		JLabel LB_LocName		= B100_FrameParts.JLabelSet(  0,125,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColLocName][3]		+":"	,11,1);
		JLabel LB_Type			= B100_FrameParts.JLabelSet(  0,150,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColType][3]			+":"	,11,1);
		
		JLabel LB_EntryDate		= B100_FrameParts.JLabelSet(  0,200,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColEntryDate][3]	+":"	,11,1);
		JLabel LB_UpdateDate	= B100_FrameParts.JLabelSet(  0,225,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColUpdateDate][3]	+":"	,11,1);
		JLabel LB_EntryUser		= B100_FrameParts.JLabelSet(  0,250,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColEntryUser][3]	+":"	,11,1);
		JLabel LB_UpdateUser	= B100_FrameParts.JLabelSet(  0,275,100,20,(String)RtLocationMstRt[M100_LocationMstRt.ColUpdateUser][3]	+":"	,11,1);
		
		final JComboBox   TB_ClCd		= B100_FrameParts.JComboBoxSet( 100, 50,200,20,B100_DefaultVariable.ClList[0],11);	//荷主コード
		final JComboBox   TB_WhCd		= B100_FrameParts.JComboBoxSet( 100, 75,200,20,B100_DefaultVariable.WhList[0],11);	//倉庫コード
		final JTextField  TB_Loc		= B100_FrameParts.JTextFieldSet(100,100,100,20,"",11,0);								//ロケーション
		final JTextField  TB_LocName	= B100_FrameParts.JTextFieldSet(100,125,100,20,"",11,0);								//ロケーション名
		final JComboBox   TB_Type		= B100_FrameParts.JComboBoxSet( 100,150,100,20,B100_DefaultVariable.LocType[0],11);//ロケタイプ
		
		final JTextField  TB_EntryDate	= B100_FrameParts.JTextFieldSet(100,200,200,20,"",11,0);	//登録日
		final JTextField  TB_UpdateDate	= B100_FrameParts.JTextFieldSet(100,225,200,20,"",11,0);	//更新日
		final JTextField  TB_EntryUser	= B100_FrameParts.JTextFieldSet(100,250,200,20,"",11,0);	//登録者
		final JTextField  TB_UpdateUser	= B100_FrameParts.JTextFieldSet(100,275,200,20,"",11,0);	//更新者
		
		//モード切替ボタン
		JButton ModeChangeBtn = B100_FrameParts.BtnSet(	210,100,100,20,"モード切替",10);
		
		TB_EntryDate.setEditable(false);
		TB_UpdateDate.setEditable(false);
		TB_EntryUser.setEditable(false);
		TB_UpdateUser.setEditable(false);
		
		if(null==TgtClCd) {TgtClCd	= "";}
		if(null==TgtWhCd) {TgtWhCd	= "";}
		if(null==TgtLoc	) {TgtLoc	= "";}
		
		if("".equals(TgtClCd)) {TgtClCd= A00000_Main.ClCd;}
		if("".equals(TgtWhCd)) {TgtWhCd= A00000_Main.ClWh;}
		
		for(int i=0;i<B100_DefaultVariable.ClList[1].length;i++) {
			if(TgtClCd.equals(B100_DefaultVariable.ClList[1][i])) {
				TB_ClCd.setSelectedIndex(i);
			}
		}
		for(int i=0;i<B100_DefaultVariable.WhList[1].length;i++) {
			if(TgtWhCd.equals(B100_DefaultVariable.WhList[1][i])) {
				TB_WhCd.setSelectedIndex(i);
			}
		}
		if("9".equals(A00000_Main.LoginUserAuthorityFG)) {
			
		}else {
			TB_ClCd.setEditable(false);
			TB_WhCd.setEditable(false);
		}
		
		if(!"".equals(TgtLoc)) {
			ArrayList<String> SearchClCd 	= new ArrayList<String>();	//荷主コード
			ArrayList<String> SearchWhCd 	= new ArrayList<String>();	//倉庫コード
			ArrayList<String> SearchLoc 	= new ArrayList<String>();	//ロケーション
			ArrayList<String> SearchLocName = new ArrayList<String>();	//ロケーション名
			ArrayList<Integer> SearchType 	= new ArrayList<Integer>();	//ロケタイプ
			boolean LocExactMatch = true;	//ロケーション完全一致
			boolean AllSearch = false;
			
			SearchClCd.add(	TgtClCd);
			SearchWhCd.add(	TgtWhCd);
			SearchLoc.add(	TgtLoc);
			
			Object[][] LocationMstRt = M100_LocationMstRt.LocationMstRt(
					SearchClCd,		//荷主コード
					SearchWhCd,		//倉庫コード
					SearchLoc,		//ロケーション
					SearchLocName,	//ロケーション名
					SearchType,		//ロケタイプ
					LocExactMatch,	//ロケーション完全一致
					AllSearch);
			
			if(1==LocationMstRt.length) {
				String GetClCd			= (String)LocationMstRt[0][M100_LocationMstRt.ColClCd];			//荷主コード
				String GetCLName01		= (String)LocationMstRt[0][M100_LocationMstRt.ColCLName01];		//荷主表記名
				String GetWhCd			= (String)LocationMstRt[0][M100_LocationMstRt.ColWhCd];			//倉庫コード
				String GetWHName		= (String)LocationMstRt[0][M100_LocationMstRt.ColWHName];			//拠点倉庫名
				String GetLoc			= (String)LocationMstRt[0][M100_LocationMstRt.ColLoc];				//ロケーション
				String GetLocName		= (String)LocationMstRt[0][M100_LocationMstRt.ColLocName];			//ロケーション名
				int GetType				= (int)LocationMstRt[0][M100_LocationMstRt.ColType];				//ロケタイプ
				String GetEntryDate		= (String)LocationMstRt[0][M100_LocationMstRt.ColEntryDate];		//登録日
				String GetUpdateDate	= (String)LocationMstRt[0][M100_LocationMstRt.ColUpdateDate];		//更新日
				String GetEntryUser		= (String)LocationMstRt[0][M100_LocationMstRt.ColEntryUser];		//登録者
				String GetUpdateUser	= (String)LocationMstRt[0][M100_LocationMstRt.ColUpdateUser];		//更新者
				
				TB_Loc.setText(GetLoc);
				TB_LocName.setText(GetLocName);
				for(int i01=0;i01<B100_DefaultVariable.LocType[1].length;i01++) {
					if(B100_DefaultVariable.LocType[1][i01].equals(""+GetType)) {
						TB_Type.setSelectedIndex(i01);
					}
				}
				TB_EntryDate.setText(GetEntryDate);
				TB_UpdateDate.setText(GetUpdateDate);
				TB_EntryUser.setText(GetEntryUser);
				TB_UpdateUser.setText(GetUpdateUser);
				
				main_fm.add(ModeChangeBtn);
				
			}else {
				TgtLoc = "";
			}
		}
		
		main_fm.add(LB_ClCd);
		main_fm.add(LB_WhCd);
		main_fm.add(LB_Loc);
		main_fm.add(LB_LocName);
		main_fm.add(LB_Type);
		
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_ClCd);
		main_fm.add(TB_WhCd);
		main_fm.add(TB_Loc);
		main_fm.add(TB_LocName);
		main_fm.add(TB_Type);
		
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		main_fm.setVisible(true);
		

		if("".equals(TgtLoc)) {
			TB_Loc.requestFocusInWindow();
		}else {
			TB_ClCd.setEnabled(false);
			TB_WhCd.setEnabled(false);
			TB_Loc.setEditable(false);
			TB_LocName.requestFocusInWindow();
		}
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String GetClCd		= B100_DefaultVariable.ClList[1][TB_ClCd.getSelectedIndex()];	//荷主コード
				String GetWhCd		= B100_DefaultVariable.WhList[1][TB_WhCd.getSelectedIndex()];	//倉庫コード
				String GetLoc		= TB_Loc.getText();			//ロケーション
				String GetLocName	= TB_LocName.getText();		//ロケーション名
				String GetType		= B100_DefaultVariable.LocType[1][TB_Type.getSelectedIndex()];//ロケタイプ
				
				if(null==GetClCd	){GetClCd		= "";}
				if(null==GetWhCd	){GetWhCd		= "";}
				if(null==GetLoc		){GetLoc		= "";}
				if(null==GetLocName	){GetLocName	= "";}
				if(null==GetType	){GetType		= "";}
				
				GetClCd		= B100_TextControl.Trim(GetClCd);
				GetWhCd		= B100_TextControl.Trim(GetWhCd);
				GetLoc		= B100_TextControl.Trim(GetLoc);
				GetLocName	= B100_TextControl.Trim(GetLocName);
				GetType		= B100_TextControl.Trim(GetType);
				
				GetType		= B100_TextControl.num_only_String(GetType);
				if("".equals(GetType)) {GetType	="0";}
				
				if("".equals(GetLocName)) {GetLocName	= GetLoc;}
				
				if("".equals(GetLoc)) {
					
				}else {
					String[][] RenewLoc = {
							 {GetClCd,GetWhCd,GetLoc,GetType,GetLocName}
							};
					
					WM100_LocationMst_03_RenewStockControl.LocationMstRenewStockControl(RenewLoc);
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					LocationMstRenewAndCreate(0,0,GetClCd,GetWhCd,GetLoc);
				}
			}
		});
		
		//モード切替ボタン押下時の挙動
		ModeChangeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				LocationMstRenewAndCreate(0,0,"","","");
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_LocationMst_00_Search.LocationMstSearch(0, 0);
			}
		});
	}
}