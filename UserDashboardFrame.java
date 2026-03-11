package com.collegesocialmedia.gui;

import java.awt.*;
import java.awt.event.*;
import com.collegesocialmedia.dao.*;

public class UserDashboardFrame extends Frame {

    int userId;

    public UserDashboardFrame(int userId) {
        this.userId = userId;
        setTitle("Dashboard - User ID: " + userId);
        setSize(600, 500);
        setLayout(new GridLayout(7, 1));

        Button btnCreatePost = new Button("Create Post");
        Button btnViewPosts = new Button("View Posts");
        Button btnComment = new Button("Comment on Post");
        Button btnViewComments = new Button("View Comments of a Post");
        Button btnLike = new Button("Like Post");
        Button btnFollow = new Button("Follow User");
        Button btnLogout = new Button("Logout");

        add(btnCreatePost);
        add(btnViewPosts);
        add(btnComment);
        add(btnViewComments);
        add(btnLike);
        add(btnFollow);
        add(btnLogout);

        // ---------------- Create Post ----------------
        btnCreatePost.addActionListener(e -> {
            String content = promptInput("Enter post content:");
            if (content != null && PostDAO.createPost(userId, content)) {
                showMessage("Post created!");
            }
        });

        // ---------------- View Posts ----------------
        btnViewPosts.addActionListener(e -> {
            String posts = PostDAO.viewAllPostsGUI();
            showText("All Posts", posts);
        });

        // ---------------- Comment on Post ----------------
        btnComment.addActionListener(e -> {
            String postIdStr = promptInput("Enter Post ID to comment:");
            String comment = promptInput("Enter your comment:");
            try {
                int postId = Integer.parseInt(postIdStr);
                if (CommentDAO.addComment(postId, userId, comment)) {
                    showMessage("Comment added!");
                }
            } catch (NumberFormatException ex) {
                showMessage("Invalid Post ID!");
            }
        });

        // ---------------- View Comments ----------------
        btnViewComments.addActionListener(e -> {
            String postIdStr = promptInput("Enter Post ID to view comments:");
            try {
                int postId = Integer.parseInt(postIdStr);
                String comments = CommentDAO.viewCommentsGUI(postId);
                showText("Comments for Post " + postId, comments);
            } catch (NumberFormatException ex) {
                showMessage("Invalid Post ID!");
            }
        });

        // ---------------- Like Post ----------------
        btnLike.addActionListener(e -> {
            String postIdStr = promptInput("Enter Post ID to like:");
            try {
                int postId = Integer.parseInt(postIdStr);
                if (LikeDAO.likePost(postId, userId)) {
                    showMessage("Post liked!");
                }
            } catch (NumberFormatException ex) {
                showMessage("Invalid Post ID!");
            }
        });

        // ---------------- Follow User ----------------
        btnFollow.addActionListener(e -> {
            String followeeStr = promptInput("Enter User ID to follow:");
            try {
                int followeeId = Integer.parseInt(followeeStr);
                if (FollowDAO.followUser(userId, followeeId)) {
                    showMessage("Followed user successfully!");
                }
            } catch (NumberFormatException ex) {
                showMessage("Invalid User ID!");
            }
        });

        // ---------------- Logout ----------------
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginRegisterFrame();
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Prompt user for input
    private String promptInput(String msg) {
        TextInputDialog tid = new TextInputDialog(this, msg);
        return tid.getInput();
    }

    // Show simple message dialog
    private void showMessage(String msg) {
        Dialog d = new Dialog(this, "Message", true);
        d.setLayout(new FlowLayout());
        d.add(new Label(msg));
        Button b = new Button("OK");
        b.addActionListener(e -> d.dispose());
        d.add(b);
        d.setSize(300, 150);
        d.setVisible(true);
    }

    // Show large text in a scrollable TextArea
    private void showText(String title, String text) {
        Dialog d = new Dialog(this, title, true);
        d.setLayout(new BorderLayout());
        TextArea ta = new TextArea(text, 20, 50, TextArea.SCROLLBARS_VERTICAL_ONLY);
        ta.setEditable(false);
        d.add(ta, BorderLayout.CENTER);
        Button b = new Button("Close");
        b.addActionListener(e -> d.dispose());
        d.add(b, BorderLayout.SOUTH);
        d.setSize(500, 400);
        d.setVisible(true);
    }
}
