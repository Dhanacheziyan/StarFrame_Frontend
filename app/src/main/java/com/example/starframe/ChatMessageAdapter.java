package com.example.starframe;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChatMessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_SENT = 0;
    private static final int TYPE_RECEIVED = 1;
    private List<ChatMessage> messages;
    
    private static android.media.MediaPlayer mediaPlayer = null;
    private static ChatMessage playingMessage = null;
    private static Runnable progressRunnable = null;
    private static final Handler progressHandler = new Handler(android.os.Looper.getMainLooper());

    public ChatMessageAdapter(List<ChatMessage> messages) {
        this.messages = messages;
    }

    private void stopAudioPlayback() {
        if (playingMessage != null) {
            playingMessage.setPlaying(false);
            playingMessage.setProgress(0);
            int pos = messages.indexOf(playingMessage);
            if (pos != -1) {
                notifyItemChanged(pos);
            }
            playingMessage = null;
        }
        if (progressRunnable != null) {
            progressHandler.removeCallbacks(progressRunnable);
            progressRunnable = null;
        }
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mediaPlayer = null;
        }
    }

    public static void cleanup() {
        if (playingMessage != null) {
            playingMessage.setPlaying(false);
            playingMessage.setProgress(0);
            playingMessage = null;
        }
        if (progressRunnable != null) {
            progressHandler.removeCallbacks(progressRunnable);
            progressRunnable = null;
        }
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mediaPlayer = null;
        }
    }

    @Override
    public int getItemViewType(int position) {
        return messages.get(position).isUser() ? TYPE_SENT : TYPE_RECEIVED;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_SENT) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message_sent, parent, false);
            return new SentViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message_received, parent, false);
            return new ReceivedViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessage message = messages.get(position);
        Context context = holder.itemView.getContext();

        if (holder instanceof SentViewHolder) {
            SentViewHolder h = (SentViewHolder) holder;
            
            // 1. Reset all visibilities
            h.tvText.setVisibility(View.GONE);
            h.cardImage.setVisibility(View.GONE);
            h.cardVideo.setVisibility(View.GONE);
            h.cvBlockingCard.setVisibility(View.GONE);
            h.cardAudio.setVisibility(View.GONE);
            h.ivSticker.setVisibility(View.GONE);
            h.layoutBubble.setVisibility(View.GONE);
            h.tvReactionBadge.setVisibility(View.GONE);

            // 2. Bind based on type
            if (message.getType() == ChatMessage.TYPE_TEXT) {
                h.layoutBubble.setVisibility(View.VISIBLE);
                h.tvText.setVisibility(View.VISIBLE);
                h.tvText.setText(message.getText());
                if (message.isRead()) {
                    h.layoutBubble.setBackgroundResource(R.drawable.bg_bubble_sent_read);
                } else {
                    h.layoutBubble.setBackgroundResource(R.drawable.bg_bubble_sent);
                }
                
                // Long press triggers reactions & reply sheet
                View.OnLongClickListener longClick = v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showReactionsAndReplySheet(message, position);
                    }
                    return true;
                };
                h.layoutBubble.setOnLongClickListener(longClick);
                h.tvText.setOnLongClickListener(longClick);

                // Bind Quoted message if present
                if (message.getQuotedMessageText() != null) {
                    h.layoutReplyPreview.setVisibility(View.VISIBLE);
                    h.tvReplySender.setText(message.getQuotedMessageSender());
                    h.tvReplyText.setText(message.getQuotedMessageText());
                } else {
                    h.layoutReplyPreview.setVisibility(View.GONE);
                }
            } else if (message.getType() == ChatMessage.TYPE_IMAGE) {
                h.cardImage.setVisibility(View.VISIBLE);
                if (message.getImageUri() != null) {
                    try {
                        h.ivImage.setImageURI(Uri.parse(message.getImageUri()));
                    } catch (Exception e) {
                        h.ivImage.setImageResource(R.drawable.cinema_banner_1);
                    }
                } else {
                    h.ivImage.setImageResource(R.drawable.cinema_banner_1);
                }

                h.cardImage.setOnClickListener(v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showFullScreenImage(message.getImageUri());
                    }
                });
            } else if (message.getType() == ChatMessage.TYPE_VIDEO) {
                h.cardVideo.setVisibility(View.VISIBLE);
                if (message.getImageUri() != null) {
                    h.ivVideoThumbnail.setImageResource(R.drawable.ic_play);
                    new Thread(() -> {
                        try {
                            android.media.MediaMetadataRetriever retriever = new android.media.MediaMetadataRetriever();
                            retriever.setDataSource(context, Uri.parse(message.getImageUri()));
                            android.graphics.Bitmap bitmap = retriever.getFrameAtTime(1000000, android.media.MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
                            retriever.release();
                            if (bitmap != null) {
                                ((android.app.Activity) context).runOnUiThread(() -> h.ivVideoThumbnail.setImageBitmap(bitmap));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                } else {
                    h.ivVideoThumbnail.setImageResource(R.drawable.cinema_banner_1);
                }
                
                View.OnClickListener openVideo = v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showFullScreenVideo(message.getImageUri());
                    }
                };
                h.cardVideo.setOnClickListener(openVideo);
            } else if (message.getType() == ChatMessage.TYPE_BLOCKING_ASSET) {
                h.cvBlockingCard.setVisibility(View.VISIBLE);
                h.tvBlockingTitle.setText(message.getBlockingPresetTitle());
                String key = message.getBlockingPresetKey();
                if ("ots".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_dop);
                } else if ("standoff".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_art);
                } else if ("interrogation".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_sound);
                } else {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_dop);
                }

                View.OnClickListener openPreset = v -> {
                    Intent intent = new Intent(context, DirectorBlockingActivity.class);
                    intent.putExtra("apply_preset", message.getBlockingPresetKey());
                    context.startActivity(intent);
                };
                h.btnOpenBlueprint.setOnClickListener(openPreset);
                h.cvBlockingCard.setOnClickListener(openPreset);
            } else if (message.getType() == ChatMessage.TYPE_AUDIO) {
                h.cardAudio.setVisibility(View.VISIBLE);
                h.sbAudioProgress.setProgress(message.getProgress());
                h.sbAudioProgress.setMax(message.getDuration() * 10); // 10 steps per second
                h.sbAudioProgress.setProgressTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                h.sbAudioProgress.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                
                // Show formatted progress / duration
                if (message.isPlaying()) {
                    h.btnAudioPlay.setImageResource(R.drawable.ic_pause);
                    int currentSec = message.getProgress() / 10;
                    h.tvAudioDuration.setText(String.format("0:%02d / 0:%02d", currentSec, message.getDuration()));
                } else {
                    h.btnAudioPlay.setImageResource(R.drawable.ic_play);
                    h.tvAudioDuration.setText(String.format("0:00 / 0:%02d", message.getDuration()));
                }

                h.btnAudioPlay.setOnClickListener(v -> {
                    if (message.isPlaying()) {
                        stopAudioPlayback();
                    } else {
                        stopAudioPlayback();
                        
                        message.setPlaying(true);
                        playingMessage = message;
                        int currentPos = messages.indexOf(message);
                        if (currentPos != -1) {
                            notifyItemChanged(currentPos);
                        }
                        
                        boolean playedReal = false;
                        try {
                            mediaPlayer = new android.media.MediaPlayer();
                            mediaPlayer.setDataSource(context, Uri.parse(message.getImageUri()));
                            mediaPlayer.prepare();
                            mediaPlayer.start();
                            playedReal = true;
                            
                            mediaPlayer.setOnCompletionListener(mp -> {
                                stopAudioPlayback();
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (mediaPlayer != null) {
                                mediaPlayer.release();
                                mediaPlayer = null;
                            }
                        }
                        
                        final boolean isReal = playedReal;
                        progressRunnable = new Runnable() {
                            @Override
                            public void run() {
                                int pos = messages.indexOf(message);
                                if (pos == -1 || playingMessage != message || !message.isPlaying()) {
                                    return;
                                }
                                
                                if (isReal && mediaPlayer != null) {
                                    try {
                                        int currentMs = mediaPlayer.getCurrentPosition();
                                        int durationMs = mediaPlayer.getDuration();
                                        if (durationMs > 0) {
                                            int progress = (int) (((float) currentMs / durationMs) * message.getDuration() * 10);
                                            message.setProgress(Math.min(progress, message.getDuration() * 10));
                                            notifyItemChanged(pos);
                                        }
                                        progressHandler.postDelayed(this, 100);
                                    } catch (Exception ex) {
                                        ex.printStackTrace();
                                    }
                                } else {
                                    int progress = message.getProgress();
                                    if (progress < message.getDuration() * 10) {
                                        message.setProgress(progress + 1);
                                        notifyItemChanged(pos);
                                        progressHandler.postDelayed(this, 100);
                                    } else {
                                        stopAudioPlayback();
                                    }
                                }
                            }
                        };
                        progressHandler.post(progressRunnable);
                    }
                });
            } else if (message.getType() == ChatMessage.TYPE_STICKER) {
                h.ivSticker.setVisibility(View.VISIBLE);
                if (message.getStickerResId() != 0) {
                    h.ivSticker.setImageResource(message.getStickerResId());
                } else {
                    h.ivSticker.setImageResource(R.drawable.starframe_logo);
                }
            }

            // Bind Reaction badge
            if (message.getReactionEmoji() != null) {
                h.tvReactionBadge.setVisibility(View.VISIBLE);
                h.tvReactionBadge.setText(message.getReactionEmoji());
            } else {
                h.tvReactionBadge.setVisibility(View.GONE);
            }

            // 3. Status Ticks
            if (h.ivTicks != null) {
                if (message.isRead()) {
                    h.ivTicks.setImageTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                } else {
                    h.ivTicks.setImageTintList(ColorStateList.valueOf(Color.parseColor("#94A3B8")));
                }
            }

        } else if (holder instanceof ReceivedViewHolder) {
            ReceivedViewHolder h = (ReceivedViewHolder) holder;
            
            // 1. Reset all visibilities
            h.tvText.setVisibility(View.GONE);
            h.cardImage.setVisibility(View.GONE);
            h.cardVideo.setVisibility(View.GONE);
            h.cvBlockingCard.setVisibility(View.GONE);
            h.cardAudio.setVisibility(View.GONE);
            h.ivSticker.setVisibility(View.GONE);
            h.tvSenderName.setVisibility(View.GONE);
            h.layoutBubble.setVisibility(View.GONE);
            h.tvReactionBadge.setVisibility(View.GONE);

            // 2. Sender Name (for Groups)
            if (message.getSenderName() != null && !message.getSenderName().isEmpty()) {
                if ("System".equalsIgnoreCase(message.getSenderName())) {
                    h.tvSenderName.setVisibility(View.GONE);
                } else {
                    h.tvSenderName.setVisibility(View.VISIBLE);
                    h.tvSenderName.setText(message.getSenderName());
                    int colorHash = Math.abs(message.getSenderName().hashCode());
                    int[] senderColors = {
                        Color.parseColor("#2563EB"),
                        Color.parseColor("#7E22CE"),
                        Color.parseColor("#C2410C"),
                        Color.parseColor("#047857"),
                        Color.parseColor("#BE123C"),
                        Color.parseColor("#0F766E")
                    };
                    int selectedColor = senderColors[colorHash % senderColors.length];
                    h.tvSenderName.setTextColor(selectedColor);
                }
            }

            // 3. Bind based on type
            if (message.getType() == ChatMessage.TYPE_TEXT) {
                h.layoutBubble.setVisibility(View.VISIBLE);
                h.tvText.setVisibility(View.VISIBLE);
                h.tvText.setText(message.getText());
                
                // Long press triggers reactions & reply sheet
                View.OnLongClickListener longClick = v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showReactionsAndReplySheet(message, position);
                    }
                    return true;
                };
                h.layoutBubble.setOnLongClickListener(longClick);
                h.tvText.setOnLongClickListener(longClick);

                if (message.getSenderName() != null && "System".equalsIgnoreCase(message.getSenderName())) {
                    h.layoutBubble.setBackgroundResource(R.drawable.tag_background);
                    h.layoutBubble.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E2E8F0")));
                    h.tvText.setTextColor(Color.parseColor("#475569"));
                    h.tvText.setTextSize(12f);
                } else {
                    h.layoutBubble.setBackgroundResource(R.drawable.bg_bubble_received);
                    h.layoutBubble.setBackgroundTintList(null); // Reset tint
                    h.tvText.setTextColor(Color.parseColor("#1E293B"));
                    h.tvText.setTextSize(15f);
                }

                // Bind Quoted message if present
                if (message.getQuotedMessageText() != null) {
                    h.layoutReplyPreview.setVisibility(View.VISIBLE);
                    h.tvReplySender.setText(message.getQuotedMessageSender());
                    h.tvReplyText.setText(message.getQuotedMessageText());
                } else {
                    h.layoutReplyPreview.setVisibility(View.GONE);
                }
            } else if (message.getType() == ChatMessage.TYPE_IMAGE) {
                h.cardImage.setVisibility(View.VISIBLE);
                if (message.getImageUri() != null) {
                    try {
                        h.ivImage.setImageURI(Uri.parse(message.getImageUri()));
                    } catch (Exception e) {
                        h.ivImage.setImageResource(R.drawable.cinema_banner_3);
                    }
                } else {
                    h.ivImage.setImageResource(R.drawable.cinema_banner_3);
                }

                h.cardImage.setOnClickListener(v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showFullScreenImage(message.getImageUri());
                    }
                });
            } else if (message.getType() == ChatMessage.TYPE_VIDEO) {
                h.cardVideo.setVisibility(View.VISIBLE);
                if (message.getImageUri() != null) {
                    h.ivVideoThumbnail.setImageResource(R.drawable.ic_play);
                    new Thread(() -> {
                        try {
                            android.media.MediaMetadataRetriever retriever = new android.media.MediaMetadataRetriever();
                            retriever.setDataSource(context, Uri.parse(message.getImageUri()));
                            android.graphics.Bitmap bitmap = retriever.getFrameAtTime(1000000, android.media.MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
                            retriever.release();
                            if (bitmap != null) {
                                ((android.app.Activity) context).runOnUiThread(() -> h.ivVideoThumbnail.setImageBitmap(bitmap));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                } else {
                    h.ivVideoThumbnail.setImageResource(R.drawable.cinema_banner_3);
                }
                
                View.OnClickListener openVideo = v -> {
                    if (context instanceof ChatActivity) {
                        ((ChatActivity) context).showFullScreenVideo(message.getImageUri());
                    }
                };
                h.cardVideo.setOnClickListener(openVideo);
            } else if (message.getType() == ChatMessage.TYPE_BLOCKING_ASSET) {
                h.cvBlockingCard.setVisibility(View.VISIBLE);
                h.tvBlockingTitle.setText(message.getBlockingPresetTitle());
                String key = message.getBlockingPresetKey();
                if ("ots".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_dop);
                } else if ("standoff".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_art);
                } else if ("interrogation".equals(key)) {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_sound);
                } else {
                    h.ivBlockingPreview.setImageResource(R.drawable.img_dop);
                }

                View.OnClickListener openPreset = v -> {
                    Intent intent = new Intent(context, DirectorBlockingActivity.class);
                    intent.putExtra("apply_preset", message.getBlockingPresetKey());
                    context.startActivity(intent);
                };
                h.btnOpenBlueprint.setOnClickListener(openPreset);
                h.cvBlockingCard.setOnClickListener(openPreset);
            } else if (message.getType() == ChatMessage.TYPE_AUDIO) {
                h.cardAudio.setVisibility(View.VISIBLE);
                h.sbAudioProgress.setProgress(message.getProgress());
                h.sbAudioProgress.setMax(message.getDuration() * 10);
                h.sbAudioProgress.setProgressTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                h.sbAudioProgress.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                
                if (message.isPlaying()) {
                    h.btnAudioPlay.setImageResource(R.drawable.ic_pause);
                    int currentSec = message.getProgress() / 10;
                    h.tvAudioDuration.setText(String.format("0:%02d / 0:%02d", currentSec, message.getDuration()));
                } else {
                    h.btnAudioPlay.setImageResource(R.drawable.ic_play);
                    h.tvAudioDuration.setText(String.format("0:00 / 0:%02d", message.getDuration()));
                }

                h.btnAudioPlay.setOnClickListener(v -> {
                    if (message.isPlaying()) {
                        stopAudioPlayback();
                    } else {
                        stopAudioPlayback();
                        
                        message.setPlaying(true);
                        playingMessage = message;
                        int currentPos = messages.indexOf(message);
                        if (currentPos != -1) {
                            notifyItemChanged(currentPos);
                        }
                        
                        boolean playedReal = false;
                        try {
                            mediaPlayer = new android.media.MediaPlayer();
                            mediaPlayer.setDataSource(context, Uri.parse(message.getImageUri()));
                            mediaPlayer.prepare();
                            mediaPlayer.start();
                            playedReal = true;
                            
                            mediaPlayer.setOnCompletionListener(mp -> {
                                stopAudioPlayback();
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (mediaPlayer != null) {
                                mediaPlayer.release();
                                mediaPlayer = null;
                            }
                        }
                        
                        final boolean isReal = playedReal;
                        progressRunnable = new Runnable() {
                            @Override
                            public void run() {
                                int pos = messages.indexOf(message);
                                if (pos == -1 || playingMessage != message || !message.isPlaying()) {
                                    return;
                                }
                                
                                if (isReal && mediaPlayer != null) {
                                    try {
                                        int currentMs = mediaPlayer.getCurrentPosition();
                                        int durationMs = mediaPlayer.getDuration();
                                        if (durationMs > 0) {
                                            int progress = (int) (((float) currentMs / durationMs) * message.getDuration() * 10);
                                            message.setProgress(Math.min(progress, message.getDuration() * 10));
                                            notifyItemChanged(pos);
                                        }
                                        progressHandler.postDelayed(this, 100);
                                    } catch (Exception ex) {
                                        ex.printStackTrace();
                                    }
                                } else {
                                    int progress = message.getProgress();
                                    if (progress < message.getDuration() * 10) {
                                        message.setProgress(progress + 1);
                                        notifyItemChanged(pos);
                                        progressHandler.postDelayed(this, 100);
                                    } else {
                                        stopAudioPlayback();
                                    }
                                }
                            }
                        };
                        progressHandler.post(progressRunnable);
                    }
                });
            } else if (message.getType() == ChatMessage.TYPE_STICKER) {
                h.ivSticker.setVisibility(View.VISIBLE);
                if (message.getStickerResId() != 0) {
                    h.ivSticker.setImageResource(message.getStickerResId());
                } else {
                    h.ivSticker.setImageResource(R.drawable.starframe_logo);
                }
            }

            // Bind Reaction badge
            if (message.getReactionEmoji() != null) {
                h.tvReactionBadge.setVisibility(View.VISIBLE);
                h.tvReactionBadge.setText(message.getReactionEmoji());
            } else {
                h.tvReactionBadge.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class SentViewHolder extends RecyclerView.ViewHolder {
        View layoutBubble;
        View layoutReplyPreview;
        TextView tvReplySender;
        TextView tvReplyText;
        TextView tvReactionBadge;
        TextView tvText;
        View cardImage;
        ImageView ivImage;
        View cardVideo;
        ImageView ivVideoThumbnail;
        View cvBlockingCard;
        ImageView ivBlockingPreview;
        TextView tvBlockingTitle;
        View btnOpenBlueprint;
        View cardAudio;
        ImageButton btnAudioPlay;
        SeekBar sbAudioProgress;
        TextView tvAudioDuration;
        ImageView ivSticker;
        ImageView ivTicks;

        public SentViewHolder(@NonNull View itemView) {
            super(itemView);
            layoutBubble = itemView.findViewById(R.id.layout_bubble_sent);
            layoutReplyPreview = itemView.findViewById(R.id.layout_reply_preview);
            tvReplySender = itemView.findViewById(R.id.tv_reply_sender);
            tvReplyText = itemView.findViewById(R.id.tv_reply_text);
            tvReactionBadge = itemView.findViewById(R.id.tv_reaction_badge);
            tvText = itemView.findViewById(R.id.tv_message_text);
            cardImage = itemView.findViewById(R.id.card_message_image);
            ivImage = itemView.findViewById(R.id.iv_message_image);
            cardVideo = itemView.findViewById(R.id.card_message_video);
            ivVideoThumbnail = itemView.findViewById(R.id.iv_video_thumbnail);
            cvBlockingCard = itemView.findViewById(R.id.cv_blocking_card);
            ivBlockingPreview = itemView.findViewById(R.id.iv_blocking_preview);
            tvBlockingTitle = itemView.findViewById(R.id.tv_blocking_title);
            btnOpenBlueprint = itemView.findViewById(R.id.btn_open_blueprint);
            cardAudio = itemView.findViewById(R.id.card_message_audio);
            btnAudioPlay = itemView.findViewById(R.id.btn_audio_play);
            sbAudioProgress = itemView.findViewById(R.id.sb_audio_progress);
            tvAudioDuration = itemView.findViewById(R.id.tv_audio_duration);
            ivSticker = itemView.findViewById(R.id.iv_message_sticker);
            ivTicks = itemView.findViewById(R.id.iv_message_ticks);
        }
    }

    static class ReceivedViewHolder extends RecyclerView.ViewHolder {
        TextView tvSenderName;
        View layoutBubble;
        View layoutReplyPreview;
        TextView tvReplySender;
        TextView tvReplyText;
        TextView tvReactionBadge;
        TextView tvText;
        View cardImage;
        ImageView ivImage;
        View cardVideo;
        ImageView ivVideoThumbnail;
        View cvBlockingCard;
        ImageView ivBlockingPreview;
        TextView tvBlockingTitle;
        View btnOpenBlueprint;
        View cardAudio;
        ImageButton btnAudioPlay;
        SeekBar sbAudioProgress;
        TextView tvAudioDuration;
        ImageView ivSticker;

        public ReceivedViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSenderName = itemView.findViewById(R.id.tv_sender_name);
            layoutBubble = itemView.findViewById(R.id.layout_bubble_received);
            layoutReplyPreview = itemView.findViewById(R.id.layout_reply_preview);
            tvReplySender = itemView.findViewById(R.id.tv_reply_sender);
            tvReplyText = itemView.findViewById(R.id.tv_reply_text);
            tvReactionBadge = itemView.findViewById(R.id.tv_reaction_badge);
            tvText = itemView.findViewById(R.id.tv_message_text);
            cardImage = itemView.findViewById(R.id.card_message_image);
            ivImage = itemView.findViewById(R.id.iv_message_image);
            cardVideo = itemView.findViewById(R.id.card_message_video);
            ivVideoThumbnail = itemView.findViewById(R.id.iv_video_thumbnail);
            cvBlockingCard = itemView.findViewById(R.id.cv_blocking_card);
            ivBlockingPreview = itemView.findViewById(R.id.iv_blocking_preview);
            tvBlockingTitle = itemView.findViewById(R.id.tv_blocking_title);
            btnOpenBlueprint = itemView.findViewById(R.id.btn_open_blueprint);
            cardAudio = itemView.findViewById(R.id.card_message_audio);
            btnAudioPlay = itemView.findViewById(R.id.btn_audio_play);
            sbAudioProgress = itemView.findViewById(R.id.sb_audio_progress);
            tvAudioDuration = itemView.findViewById(R.id.tv_audio_duration);
            ivSticker = itemView.findViewById(R.id.iv_message_sticker);
        }
    }
}
