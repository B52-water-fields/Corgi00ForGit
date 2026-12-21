import java.awt.Font;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_Stock_33_InventryDataCsvEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void StockInventryDataCsvEntry(int x,int y,String TgtLoc,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,850,800,"Corgi00棚卸情報登録（csv）　WT100_Stock_33_InventryDataCsvEntry","ZK");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00棚卸情報登録（csv）.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtStockInventory	= WT100_Stock_30_Inventory.RtStockInventory();
		
		Object[][] NeedCol = {
				//WT100_Stock_31_InventryDataArrayEntryと並び順揃える
				 {(String)RtStockInventory[WT100_Stock_30_Inventory.ColWhCd][3]			,1, 0}	//倉庫コード
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColClCd][3]			,1, 1}	//荷主コード
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColLoc][3]				,1, 2}	//ロケ
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColItemCd][3]			,1, 3}	//商品CD
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColLot][3]				,1, 4}	//ロット
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColExpDate][3]			,2, 5}	//賞味期限
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColActualDate][3]		,2, 6}	//入荷日
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColAfterQty][3]		,0, 7}	//調整後在庫
				,{(String)RtStockInventory[WT100_Stock_30_Inventory.ColMsg][3]				,1, 8}	//調整コメント
				};
		JLabel LB_SheetList	= B100_FrameParts.JLabelSet(	10, 40,600,20,"以下のデータを登録しようとしています",11,0);
		main_fm.add(LB_SheetList);
		
		String[] columnNames01 = new String[NeedCol.length+1];
		columnNames01[0] = "Fg";
		for(int i=0;i<NeedCol.length;i++) {columnNames01[i+1] = (String)NeedCol[i][0];}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;

		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);
		for(int i=0;i<NeedCol.length;i++) {
			if(0==(int)NeedCol[i][1]) {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	
			}else {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	
			}
		}
		
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,65,800,600,tb01);
		main_fm.add(scpn01);
		
		String[][] CSVRead	= B100_TextRead.CSVRead(TgtFilePath,"");
		//ヘッダ行取得⇒フィールド名判定
		//必要フィールドなければシート選択に戻る
		boolean ErrFg = false;
		if(null==CSVRead||0==CSVRead.length) {
			ErrFg = true;
		}else {
			for(int i01=0;i01<NeedCol.length;i01++) {
				boolean UnHitFg = true;
				
				for(int i02=0;i02<CSVRead[0].length;i02++) {
					if(((String)NeedCol[i01][0]).equals(""+CSVRead[0][i02])) {
						UnHitFg = false;
						NeedCol[i01][2] = i02;
						
						i02=1+CSVRead[0].length;
					}
				}
				if(UnHitFg) {
					ErrFg = true;
				}
			}
		}
		
		if(ErrFg) {
			SetX=main_fm.getX();
			SetY=main_fm.getY();

			main_fm.setVisible(false);
			main_fm.dispose();
			
			String Msg = "ヘッダ行で取込ファイルのレイアウト判別ができませんでした。\n確認しやがれください\n";
			for(int i=0;i<NeedCol.length;i++) {
				if(0<i&&0==i%5) {
					Msg = Msg + (String)NeedCol[i][0] + ",\n";
				}else {
					Msg = Msg + (String)NeedCol[i][0] + ",";
				}
			}
			Msg = Msg+"\nがヘッダに必要です";
			
			JOptionPane.showMessageDialog(null, Msg);
			WT100_Stock_31_InventryDataArrayEntry.StockInventryDataArrayEntry(0,0,TgtLoc,null);
		}else {
			for(int i=1;i<CSVRead.length;i++) {
				Object[] SetOb = new Object[NeedCol.length+1];
				SetOb[ 0] = false;
				boolean EntryFg = false;
				
				for(int i01=0;i01<NeedCol.length;i01++) {
					SetOb[i01+1] = CSVRead[i][(int)NeedCol[i01][2]];
					
					//文字列項目に何か入力されていれば登録対象
					if(1==(int)NeedCol[i01][1]) {
						SetOb[i01+1]=B100_TextControl.Trim((String)SetOb[i01+1]);
						if(!"".equals((String)SetOb[i01+1])) {
							EntryFg = true;
						}
					}
					
					if(0==(int)NeedCol[i01][1]) {
						SetOb[i01+1]=B100_TextControl.TextToInt(""+SetOb[i01+1]);
					}
					if(2==(int)NeedCol[i01][1]) {
						SetOb[i01+1]=B100_TextControl.TextToDate(""+SetOb[i01+1]);
					}
				}
				if(EntryFg) {
					MainFmTableModel.addRow(SetOb);
				}
			}
			
			main_fm.setVisible(true);
		}
		
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					int ColCount = MainFmTableModel.getColumnCount()-1;
					String[][] SourseData	= new String[RowCount][ColCount];
					
					for(int i01=0;i01<RowCount;i01++) {
						for(int i02=1;i02<ColCount+1;i02++) {
							SourseData[i01][i02-1]	= "" + MainFmTableModel.getValueAt(i01, i02);
						}
					}
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					//ファイルバックアップ
					B100_FolderCheck.FileBackUpNormal(TgtFilePath) ;
					
					WT100_Stock_31_InventryDataArrayEntry.StockInventryDataArrayEntry(0,0,TgtLoc,SourseData);
					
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
				WT100_Stock_31_InventryDataArrayEntry.StockInventryDataArrayEntry(0,0,TgtLoc,null);
			}
		});
	}
}