import java.awt.Graphics2D;
import java.awt.Window;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class B100_Snapshot{
	//現在画面をスナップショットとってPng保存する
	public static void Snapshot(JButton SnapshotBtn,String FileName) {
		//保存先選択
		String Selected = B100_FolderSelect.FolderSelect("出力先選択");
		
		if(null!=Selected) {
			String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
			Window Win = SwingUtilities.getWindowAncestor(SnapshotBtn);
			String FilePath = Selected+"\\"+NowDTM+FileName;
			
			BufferedImage Img = new BufferedImage(
				    Win.getWidth(),
				    Win.getHeight(),
				    BufferedImage.TYPE_INT_RGB
				);
	
				Graphics2D G2 = Img.createGraphics();
	
				try {
				    Win.printAll(G2);
				    ImageIO.write(Img, "png", new File(FilePath));
				    JOptionPane.showMessageDialog(null, FilePath+"にスナップショット保存しました");
				} catch (IOException e) {
					e.printStackTrace();
				} finally {
				    G2.dispose();
				}
		}
	}
}